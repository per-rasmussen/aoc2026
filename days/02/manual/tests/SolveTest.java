import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolveTest {

    static String resourceAsString(String name) throws IOException {
        try (var in = SolveTest.class.getResourceAsStream("/" + name)) {
            if (in == null) {
                throw new IOException("Resource not found: " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @ParameterizedTest
    @CsvSource({
            "obbvb, 16",
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35"
    })
    void testPart1OnPuzzleExamples(String program, String expectedDistance) {
        assertEquals(expectedDistance, Solve.part1(program));
    }

    @Test
    void testPart1OnOwnTestData() throws IOException {
        // gryvvbo followed by a line break, like the real input: 3 + 3 + 2 + 3 + 6 + 5 + 3 = 25
        assertEquals("25", Solve.part1(resourceAsString("testdata.txt")));
    }

    @ParameterizedTest
    @CsvSource({
            "rybryb, 32",
            "vrvbvg, 33",
            "groovyyoyo, 55",
            "roygbvroygbvroygbv, 103"
    })
    void testPart2OnPuzzleExamples(String program, String expectedDistance) {
        assertEquals(expectedDistance, Solve.part2(program));
    }
}
