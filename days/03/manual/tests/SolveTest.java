import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolveTest {

    static String resourceAsString(String name) throws IOException {
        try (var in = SolveTest.class.getResourceAsStream("/" + name)) {
            if (in == null) {
                throw new IOException("Resource not found: " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    static Stream<Arguments> puzzleExamples() {
        return Stream.of(
                Arguments.of("1", """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """),
                Arguments.of("1", """
                        .#..#
                        .....
                        .....
                        .#..#
                        .....
                        """),
                Arguments.of("1", """
                        .....
                        .....
                        .##..
                        .##..
                        .....
                        """),
                Arguments.of("1", """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                        """),
                Arguments.of("2", """
                        #..#
                        .##.
                        .##.
                        #..#
                        """),
                Arguments.of("2", """
                        #...#
                        .....
                        ..#.#
                        .....
                        #.#.#
                        """),
                Arguments.of("2", """
                        #...#..
                        .......
                        ..#...#
                        .......
                        #...#..
                        .......
                        ..#...#
                        """),
                Arguments.of("2", """
                        .##..
                        .##.#
                        .....
                        #.##.
                        ..##.
                        """),
                Arguments.of("5", """
                        #.#.#
                        .....
                        #.#.#
                        .....
                        #.#.#
                        """),
                Arguments.of("30", """
                        #####
                        #####
                        #####
                        #####
                        #####
                        """)
        );
    }

    @ParameterizedTest
    @MethodSource("puzzleExamples")
    void testPart1OnPuzzleExamples(String expectedSquares, String map) {
        assertEquals(expectedSquares, Solve.part1(map));
    }

    static Stream<Arguments> puzzleExamplesWithRotatedSquares() {
        return Stream.of(
                Arguments.of("1", """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """),
                Arguments.of("1", """
                        .#...
                        ....#
                        .....
                        #....
                        ...#.
                        """),
                Arguments.of("1", """
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                        """),
                Arguments.of("1", """
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....
                        """),
                Arguments.of("6", """
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                        """),
                Arguments.of("6", """
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..
                        """),
                Arguments.of("5", """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                        """),
                Arguments.of("196", """
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        """)
        );
    }

    @ParameterizedTest
    @MethodSource("puzzleExamplesWithRotatedSquares")
    void testPart2OnPuzzleExamples(String expectedSquares, String map) {
        assertEquals(expectedSquares, Solve.part2(map));
    }

}
