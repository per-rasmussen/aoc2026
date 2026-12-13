import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.LongUnaryOperator;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Solve {

    static final long MAX_DISPLAYED = 9999;
    static final int PRESSES_IN_PART_1 = 3;
    static final int UNLIMITED_PRESSES = Integer.MAX_VALUE;

    static final Pattern BUTTON_REGEXP = Pattern.compile("\\[(?:"
            + "(?<append>\\d+)"
            + "|\\*(?<multiply>\\d+)"
            + "|/(?<divide>\\d+)"
            + "|(?<from>\\d+)->(?<to>\\d+)"
            + "|(?<oct>oct)"
            + "|(?<bksp>bksp)"
            + ")]");

    static void main(String[] args) throws IOException {
        int part;
        try {
            part = parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day05.jar --part 1|2 < input.txt");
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
        return sum(reachableValues(parseButtons(input), PRESSES_IN_PART_1));
    }

    static String part2(String input) {
        return sum(reachableValues(parseButtons(input), UNLIMITED_PRESSES));
    }

    private static String sum(Set<Long> values) {
        return String.valueOf(values.stream().mapToLong(Long::longValue).sum());
    }

    static Set<Long> reachableValues(List<LongUnaryOperator> buttons, int maxPresses) {
        Set<Long> reachable = new HashSet<>(Set.of(0L));
        Set<Long> newest = Set.of(0L);

        for (int presses = 1; presses <= maxPresses && !newest.isEmpty(); presses++) {
            newest = newest.stream()
                    .flatMap(displayed -> buttons.stream().map(button -> press(button, displayed)))
                    .filter(value -> !reachable.contains(value))
                    .collect(Collectors.toSet());
            reachable.addAll(newest);
        }
        return reachable;
    }

    static long press(LongUnaryOperator button, long displayed) {
        long result = button.applyAsLong(displayed);
        return result > MAX_DISPLAYED ? displayed : result;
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
        if (match.group("bksp") != null) {
            return value -> value / 10;
        }
        throw new IllegalArgumentException("Unknown button: " + match.group());
    }
}
