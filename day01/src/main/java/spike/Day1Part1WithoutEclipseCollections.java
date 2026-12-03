package spike;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Comparator.reverseOrder;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day1Part1WithoutEclipseCollections {
    static void main() throws IOException {
//        List<String> lines = readInputLines("/example.txt");
        List<String> lines = readInputLines("/input.txt");
        Map<Integer, Long> frequencyOfIds = lines.stream()
                .collect(groupingBy(Integer::valueOf, counting()));
        long thirdHighestFrequency = frequencyOfIds.values().stream()
                .sorted(reverseOrder())
                .skip(2)
                .findFirst()
                .orElseThrow();
        int product = frequencyOfIds.entrySet().stream()
                .filter(entry -> entry.getValue() >= thirdHighestFrequency)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
        System.out.println(product);
    }

    @SuppressWarnings("SameParameterValue")
    private static List<String> readInputLines(String name) throws IOException {
        try (var in = new BufferedReader(new InputStreamReader(requireNonNull(Day1Part1WithoutEclipseCollections.class.getResourceAsStream(name)), UTF_8))) {
            return in.lines().toList();
        }
    }
}
