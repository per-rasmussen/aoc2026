import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class SolveTest {

    static String resourceAsString(String name) throws IOException {
        try (var in = SolveTest.class.getResourceAsStream("/" + name)) {
            if (in == null) {
                throw new IOException("Resource not found: " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void parsesPartArgument() {
        assertEquals(1, Solve.parsePart(new String[] {"--part", "1"}));
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> Solve.parsePart(new String[] {}));
        assertThrows(IllegalArgumentException.class, () -> Solve.parsePart(new String[] {"--part", "3"}));
        // part 2 is not implemented yet
        assertThrows(IllegalArgumentException.class, () -> Solve.parsePart(new String[] {"--part", "2"}));
    }


    @Test
    void testPart1() throws IOException {
        // most common 44, 12, 7 in test data: 44 * 12 * 7 = 3696
        assertEquals("3696", Solve.part1(resourceAsString("testdata.txt")));
    }

    @Test
    void testPart1IgnoresBlankLinesAndSurroundingWhitespace() throws IOException {
        // 5 x3, 6 x2, 7 x2, 8 x1: 5 * 6 * 7 = 210
        assertEquals("210", Solve.part1(resourceAsString("testdata-whitespace.txt")));
    }

    @Test
    void testPart1WithTieInsideTopThree() throws IOException {
        // 2, 3 and 4 all occur twice, 9 once. The order among the tied ids does not matter: 2 * 3 * 4 = 24
        assertEquals("24", Solve.part1(resourceAsString("testdata-tie.txt")));
    }

}
