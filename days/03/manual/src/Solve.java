import java.io.IOException;
import java.util.function.IntUnaryOperator;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    static void main(String[] args) throws IOException {
        int part;
        try {
            part = parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day03.jar --part 1|2 < input.txt");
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
        return String.valueOf(Forest.parse(input).countAlignedSquares());
    }

    static String part2(String input) {
        return String.valueOf(Forest.parse(input).countSquaresAtAnyRotation());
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

        int countAlignedSquares() {
            return countSquares(size -> 0);
        }

        int countSquaresAtAnyRotation() {
            return countSquares(size -> size - 1);
        }

        private int countSquares(IntUnaryOperator maxOffsetForSize) {
            int squareCount = 0;
            for (int size = 1; size <= maxSquareSize(); size++) {
                int maxOffset = maxOffsetForSize.applyAsInt(size);
                for (int top = 0; top + size < height(); top++) {
                    for (int left = 0; left + size < width(); left++) {
                        squareCount += countSquaresInBox(top, left, size, maxOffset);
                    }
                }
            }
            return squareCount;
        }

        private int countSquaresInBox(int top, int left, int size, int maxOffset) {
            int squareCount = 0;
            for (int offset = 0; offset <= maxOffset; offset++) {
                if (hasSquareAt(top, left, size, offset)) {
                    squareCount++;
                }
            }
            return squareCount;
        }

        private boolean hasSquareAt(int top, int left, int size, int offset) {
            boolean topCorner = hasTree(top, left + offset);
            boolean rightCorner = hasTree(top + offset, left + size);
            boolean bottomCorner = hasTree(top + size, left + size - offset);
            boolean leftCorner = hasTree(top + size - offset, left);
            return topCorner && rightCorner && bottomCorner && leftCorner;
        }

        private boolean hasTree(int row, int col) {
            return trees[row][col];
        }

        private int height() {
            return trees.length;
        }

        private int width() {
            return trees.length == 0 ? 0 : trees[0].length;
        }

        private int maxSquareSize() {
            return Math.min(height(), width()) - 1;
        }
    }
}
