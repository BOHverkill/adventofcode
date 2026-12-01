package org.bohverkill.adventofcode2026;

import org.bohverkill.utils.MathUtils;
import org.bohverkill.utils.Utils;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day1 {

    static void main() {
//        final String name = "/2026/Day1_example";
        final String name = "/2026/Day1_input";
        Stream<Integer> input = Utils.getInputLines(name).map(Integer::parseInt);

        Map<Long, List<Integer>> countMap = input.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(Map.Entry::getKey, Collectors.toList())));

        int out = countMap.keySet().stream().sorted(Comparator.reverseOrder()).flatMap(l1 -> countMap.get(l1).stream()).limit(3).reduce(1, MathUtils::times);
        System.out.println("Part 1: " + out);

        out = countMap.keySet().stream().sorted().flatMap(l -> countMap.get(l).stream()).limit(3).reduce(1, MathUtils::times);
        System.out.println("Part 2: " + out);
    }
}
