import java.io.IOException;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    // The waypoint colors in the order they repeat: red, orange, yellow, green, blue, violet.
    static final String WAYPOINT_ORDER = "roygbv";

    // Steps forward to the next waypoint of a color.
    // Row = the color the robot stands on, column = the color it goes to.
    static final int[][] DISTANCE_MATRIX = {
            {6,1,2,3,4,5},
            {5,6,1,2,3,4},
            {4,5,6,1,2,3},
            {3,4,5,6,1,2},
            {2,3,4,5,6,1},
            {1,2,3,4,5,6}
    };

    static void main(String[] args) throws IOException {
        try {
            parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day02.jar --part 1 < input.txt");
            System.exit(2);
            return;
        }

        String input = new String(System.in.readAllBytes(), UTF_8);
        System.out.println(part1(input));
    }

    static int parsePart(String[] args) {
        if (args.length == 2 && args[0].equals("--part")) {
            if (args[1].equals("1")) return 1;
        }
        throw new IllegalArgumentException("Specify --part 1 (part 2 is not implemented yet)");
    }

    static String part1(String input) {

        if (input.isEmpty()) {
            return "0";
        }

        String trimmed = input.trim();

        char current = 'r';
        int distance = 0;
        for (int i = 0; i < trimmed.length(); i++) {
            char next = trimmed.charAt(i);
            distance += distanceBetween(current, next);
            current = next;
        }

        return String.valueOf(distance);
    }

    static int distanceBetween(char from, char to) {
        return DISTANCE_MATRIX[indexOfColor(from)][indexOfColor(to)];
    }

    static int indexOfColor(char color) {
        int index = WAYPOINT_ORDER.indexOf(color);
        if (index == -1) {
            throw new IllegalArgumentException("Invalid color coding: " + color);
        }
        return index;
    }
}
