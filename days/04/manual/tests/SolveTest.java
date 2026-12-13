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
            "rgbrgbrgbr, 3",
            "?rv, 2",
            "o??v???y, 5",
            "??bg?v??, 4",
            "??b?????, 1",
            "???, 1"
    })
    void testPart1OnSingleBarcodes(String barcode, String expectedInstructions) {
        assertEquals(expectedInstructions, Solve.part1(barcode + "\n"));
    }

    @Test
    void testPart1OnPuzzleExample() {
        String barcodes = """
                rgbrgbrgbr
                ?rv
                o??v???y
                ??bg?v??
                ??b?????
                ???
                """;
        assertEquals("16", Solve.part1(barcodes));
    }

    @Test
    void testPart2OnPuzzleExample() {
        String document = """
                rro??
                ?g
                ?g???
                ??r?????
                ??g?
                ??
                yy?v?o
                ???v
                b?g??
                ?y??v?or
                ????r?o
                ??
                ?????
                ?r??v?r
                """;
        assertEquals("16", Solve.part2(document));
    }
}
