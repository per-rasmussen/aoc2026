import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.LongUnaryOperator;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    static final int MAX_PRESSES = 3;

    static final Pattern BUTTON_REGEXP = Pattern.compile(
            "\\[(?:(?<append>\\d+)|\\*(?<multiply>\\d+)|/(?<divide>\\d+)"
                    + "|(?<from>\\d+)->(?<to>\\d+)|(?<oct>oct)|(?<bksp>bksp))]");

    static void main(String[] args) throws IOException {
        try {
            parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day05.jar --part 1 < input.txt");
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
        Set<Long> reachable = reachableValues(parseButtons(input), MAX_PRESSES);
        return String.valueOf(reachable.stream().mapToLong(Long::longValue).sum());
    }

    static Set<Long> reachableValues(List<LongUnaryOperator> buttons, int maxPresses) {
        return combinationsOfUpTo(maxPresses, buttons).stream()
                .map(combination -> combination.applyAsLong(0))
                .collect(Collectors.toSet());
    }

    static List<LongUnaryOperator> combinationsOfUpTo(int maxPresses, List<LongUnaryOperator> buttons) {
        List<LongUnaryOperator> withSameLength = List.of(LongUnaryOperator.identity());
        List<LongUnaryOperator> combinations = new ArrayList<>(withSameLength);
        for (int presses = 1; presses <= maxPresses; presses++) {
            withSameLength = withSameLength.stream()
                    .flatMap(combination -> buttons.stream().map(combination::andThen))
                    .toList();
            combinations.addAll(withSameLength);
        }
        return combinations;
    }

    static List<LongUnaryOperator> parseButtons(String input) {
        return BUTTON_REGEXP.matcher(input).results()
                .map(Solve::toButton)
                .toList();
    }

    private static LongUnaryOperator toButton(MatchResult match) {
        if (match.group("append") != null) {
            String digits = match.group("append");
            return value -> value == 0 ? Long.parseLong(digits) : Long.parseLong(value + digits);
        }
        if (match.group("multiply") != null) {
            long factor = Long.parseLong(match.group("multiply"));
            return value -> value * factor;
        }
        if (match.group("divide") != null) {
            long divisor = Long.parseLong(match.group("divide"));
            return value -> value / divisor;
        }
        if (match.group("from") != null) {
            String from = match.group("from");
            String to = match.group("to");
            return value -> Long.parseLong(String.valueOf(value).replace(from, to));
        }
        if (match.group("oct") != null) {
            return value -> Long.parseLong(Long.toOctalString(value));
        }
        return value -> value / 10;
    }
}
