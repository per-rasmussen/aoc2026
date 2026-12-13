import java.io.IOException;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    static final char UNREADABLE = '?';

    static void main(String[] args) throws IOException {
        int part;
        try {
            part = parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day04.jar --part 1|2 < input.txt");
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
        return String.valueOf(input.lines().mapToInt(Solve::fewestInstructions).sum());
    }

    static String part2(String input) {
        String barcode = input.lines().collect(Collectors.joining());
        return String.valueOf(fewestInstructions(barcode));
    }

    static int fewestInstructions(String barcode) {
        return IntStream.rangeClosed(1, barcode.length())
                .filter(length -> fitsWithLength(barcode, length))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No length fits the barcode: " + barcode));
    }

    static boolean fitsWithLength(String barcode, int length) {
        char[] columnColors = new char[length];

        for (int i = 0; i < barcode.length(); i++) {
            char color = barcode.charAt(i);
            if (color == UNREADABLE) {
                continue;
            }

            int column = i % length;
            if (columnColors[column] == 0) {
                columnColors[column] = color;
            } else if (columnColors[column] != color) {
                return false;
            }
        }
        return true;
    }
}
