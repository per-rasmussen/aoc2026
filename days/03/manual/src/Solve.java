import java.io.IOException;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    static void main(String[] args) throws IOException {
        try {
            parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day03.jar --part 1 < input.txt");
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
        return String.valueOf(Forest.parse(input).countSquares());
    }

    record Forest(boolean[][] trees) {

        static Forest parse(String input) {
            boolean[][] trees = input.lines()
                    .map(Forest::parseRow)
                    .toArray(boolean[][]::new);
            return new Forest(trees);
        }

        private static boolean[] parseRow(String line) {
            boolean[] row = new boolean[line.length()];
            for (int col = 0; col < line.length(); col++) {
                row[col] = isTree(line.charAt(col));
            }
            return row;
        }

        private static boolean isTree(char symbol) {
            return switch (symbol) {
                case '#' -> true;
                case '.' -> false;
                default -> throw new IllegalArgumentException("Invalid map symbol: " + symbol);
            };
        }

        boolean hasTree(int row, int col) {
            return trees[row][col];
        }

        int height() {
            return trees.length;
        }

        int width() {
            return trees.length == 0 ? 0 : trees[0].length;
        }

        int maxSquareSize() {
            return Math.min(height(), width()) - 1;
        }

        int countSquares() {
            int squareCount = 0;
            for (int size = 1; size <= maxSquareSize(); size++) {
                for (int top = 0; top + size < height(); top++) {
                    for (int left = 0; left + size < width(); left++) {
                        if (hasSquareAt(top, left, size)) {
                            squareCount++;
                        }
                    }
                }
            }
            return squareCount;
        }

        // The caller keeps top + size and left + size inside the map.
        private boolean hasSquareAt(int top, int left, int size) {
            return hasTree(top, left)
                    && hasTree(top + size, left)
                    && hasTree(top, left + size)
                    && hasTree(top + size, left + size);
        }
    }
}
