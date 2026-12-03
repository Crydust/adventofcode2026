package spike;

import org.eclipse.collections.api.factory.primitive.IntIntMaps;
import org.eclipse.collections.api.map.primitive.MutableIntIntMap;
import org.eclipse.collections.api.set.primitive.MutableIntSet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;

public class Day1Part2 {
    static void main() throws IOException {
//        List<String> lines = readInputLines("/example.txt");
        List<String> lines = readInputLines("/input.txt");
        MutableIntIntMap frequencyOfIds = IntIntMaps.mutable.empty();
        lines.stream()
                .mapToInt(Integer::parseInt)
                .forEach(id -> frequencyOfIds.updateValue(id, 0, frequency -> frequency + 1));
        int thirdLowestFrequency = frequencyOfIds.values()
                .toSortedList()
                .get(2);
        AtomicInteger product = new AtomicInteger(1);
        frequencyOfIds.select((_, frequency) -> frequency <= thirdLowestFrequency)
                .keySet()
                .each(id -> product.set(product.get() * id));
        System.out.println(product.get());
    }

    @SuppressWarnings("SameParameterValue")
    private static List<String> readInputLines(String name) throws IOException {
        try (var in = new BufferedReader(new InputStreamReader(requireNonNull(Day1Part1.class.getResourceAsStream(name)), UTF_8))) {
            return in.lines().toList();
        }
    }
}