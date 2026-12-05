import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    // The waypoint colors in the order they repeat: red, orange, yellow, green, blue, violet.
    static final String WAYPOINT_COLORS = "roygbv";

    // Steps forward to the next waypoint of a color.
    // Row = the color the robot stands on, column = the color it goes to.
    static final int[][] DISTANCE_MATRIX = {
            {6, 1, 2, 3, 4, 5},
            {5, 6, 1, 2, 3, 4},
            {4, 5, 6, 1, 2, 3},
            {3, 4, 5, 6, 1, 2},
            {2, 3, 4, 5, 6, 1},
            {1, 2, 3, 4, 5, 6}
    };

    static void main(String[] args) throws IOException {
        int part;
        try {
            part = parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day02.jar --part 1|2 < input.txt");
            System.exit(2);
            return;
        }

        String input = new String(System.in.readAllBytes(), UTF_8);
        System.out.println(part == 1 ? part1(input) : part2(input));
    }

    static int parsePart(String[] args) {
        if (args.length == 2 && args[0].equals("--part")) {
            if (args[1].equals("1")) return 1;
            if (args[1].equals("2")) return 2;
        }
        throw new IllegalArgumentException("Specify --part 1 or --part 2");
    }

    static String part1(String input) {
        return String.valueOf(totalDistance(input.trim()));
    }

    static String part2(String input) {
        return String.valueOf(totalDistance(reorder(input.trim())));
    }

    static int totalDistance(String program) {
        char current = 'r';
        int distance = 0;
        for (char next : program.toCharArray()) {
            distance += distanceBetween(current, next);
            current = next;
        }
        return distance;
    }

    static String reorder(String program) {
        Map<Character, Integer> cardsLeft = countCards(program);

        StringBuilder reordered = new StringBuilder();
        char current = 'r';
        for (int i = 0; i < program.length(); i++) {
            char next = furthestAvailableColor(current, cardsLeft);
            cardsLeft.put(next, cardsLeft.get(next) - 1);
            reordered.append(next);
            current = next;
        }
        return reordered.toString();
    }

    static Map<Character, Integer> countCards(String program) {
        Map<Character, Integer> cards = new HashMap<>();
        for (char color : WAYPOINT_COLORS.toCharArray()) {
            cards.put(color, 0);
        }
        for (char color : program.toCharArray()) {
            indexOfColor(color);
            cards.put(color, cards.get(color) + 1);
        }
        return cards;
    }

    static int distanceBetween(char from, char to) {
        return DISTANCE_MATRIX[indexOfColor(from)][indexOfColor(to)];
    }

    static int indexOfColor(char color) {
        int index = WAYPOINT_COLORS.indexOf(color);
        if (index == -1) {
            throw new IllegalArgumentException("Invalid color coding: " + color);
        }
        return index;
    }

    static char furthestAvailableColor(char current, Map<Character, Integer> cardsLeft) {
        return cardsLeft.entrySet().stream()
                .filter(e -> e.getValue() > 0)
                .map(Map.Entry::getKey)
                .max(Comparator.comparingInt(color -> distanceBetween(current, color)))
                .orElseThrow(() -> new IllegalStateException("No color cards left"));
    }
}
