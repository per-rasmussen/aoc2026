import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static java.lang.String.valueOf;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Collections.reverseOrder;
import static java.util.Map.Entry.comparingByValue;

public class Solve {

    static void main(String[] args) throws IOException {
        try {
            parsePart(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java -jar day01.jar --part 1 < input.txt");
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
        Map<Integer, Long> frequencyMap = Pattern.compile("\\s+")
                .splitAsStream(input)
                .filter(t -> !t.isEmpty())   // leading whitespace yields an empty first token
                .map(Integer::valueOf)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return valueOf(frequencyMap.entrySet().stream()
                .sorted(reverseOrder(comparingByValue()))
                .limit(3)
                .mapToLong(Entry::getKey)
                .reduce(1, Math::multiplyExact));
    }
}
