import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import java.util.function.LongUnaryOperator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolveTest {

    @ParameterizedTest
    @CsvSource({
            "[3], 0, 3",
            "[3], 3, 33",
            "[*11], 0, 0",
            "[*11], 123, 1353",
            "[/7], 118, 16",
            "[/7], 16, 2",
            "[1->8], 101, 808",
            "[0->8], 0, 8",
            "[oct], 123, 173",
            "[oct], 173, 255",
            "[bksp], 26, 2",
            "[bksp], 2, 0",
            "[bksp], 0, 0"
    })
    void testParsedButtonOnPuzzleExamples(String buttonText, long displayed, long expected) {
        LongUnaryOperator button = Solve.parseButtons(buttonText).getFirst();
        assertEquals(expected, button.applyAsLong(displayed));
    }

    @Test
    void testParsesEveryButtonOnTheLineInOrder() {
        var buttons = Solve.parseButtons("[9] [*9] [/2] [1->9] [oct] [bksp]\n");
        assertEquals(6, buttons.size());
        assertEquals(189, buttons.get(0).applyAsLong(18));
        assertEquals(162, buttons.get(1).applyAsLong(18));
        assertEquals(9, buttons.get(2).applyAsLong(18));
        assertEquals(98, buttons.get(3).applyAsLong(18));
        assertEquals(22, buttons.get(4).applyAsLong(18));
        assertEquals(1, buttons.get(5).applyAsLong(18));
    }

    @Test
    void testPart1OnPuzzleExample() {
        assertEquals("4268", Solve.part1("[9] [*9] [/2] [1->9] [oct] [bksp]\n"));
    }

    @Test
    void testReachableValuesOnPuzzleExample() {
        var buttons = Solve.parseButtons("[9] [*9] [/2] [1->9] [oct] [bksp]\n");
        assertEquals(
                Set.of(0L, 1L, 2L, 4L, 5L, 8L, 9L, 11L, 13L, 36L, 40L, 49L, 81L, 89L, 99L,
                        119L, 121L, 143L, 729L, 819L, 891L, 999L),
                Solve.reachableValues(buttons, 3));
    }

    @Test
    void testPart2OnPuzzleExample() {
        assertEquals("35332647", Solve.part2("[9] [*9] [/2] [1->9] [oct] [bksp]\n"));
    }

    @Test
    void testPressDoesNothingWhenTheResultHasMoreThanFourDigits() {
        LongUnaryOperator timesTwo = Solve.parseButtons("[*2]").getFirst();
        assertEquals(8192, Solve.press(timesTwo, 4096));
        assertEquals(8192, Solve.press(timesTwo, 8192));
    }
}
