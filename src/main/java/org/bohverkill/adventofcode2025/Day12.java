package org.bohverkill.adventofcode2025;

import org.bohverkill.models.Pair;
import org.bohverkill.models.Triple;
import org.bohverkill.utils.StringUtils;
import org.bohverkill.utils.Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Day12 {
    private static final Pattern REGION_PATTERN = Pattern.compile("^(\\d+)x(\\d+): (([0-9]+ ?)+)$");

    static void main() {
//        final String name = "/2025/Day12_example";
        final String name = "/2025/Day12_input";
        final Pair<List<List<List<String>>>, List<Triple<Integer, Integer, List<Integer>>>> input = parse(Utils.getInput(name));
        task1(input);
    }

    private static void task1(Pair<List<List<List<String>>>, List<Triple<Integer, Integer, List<Integer>>>> input) {
        int count = 0;
        for (Triple<Integer, Integer, List<Integer>> triple : input.b()) {
            int regionSize = triple.a() * triple.b();
            int sum = IntStream.range(0, triple.c().size()).map(i -> triple.c().get(i) * input.a().get(i).stream().mapToInt(strings -> strings.stream().mapToInt(s -> StringUtils.countOccurrence(s, "#")).sum()).sum()).sum();
            if (sum <= regionSize) {
                count++;
            }
        }
        System.out.println("Part 1: " + count);
    }

    private static Pair<List<List<List<String>>>, List<Triple<Integer, Integer, List<Integer>>>> parse(final String input) {
        List<String> blocks = Arrays.asList(input.split("\n\n"));

        List<List<List<String>>> shapes = new ArrayList<>(blocks.size() - 1);
        for (String block : blocks.subList(0, blocks.size() - 1)) {
            String[] split = block.split("\n");
            int index = Integer.parseInt(split[0].replace(":", ""));
            List<List<String>> shape = new ArrayList<>();
            for (int i = 1; i < split.length; i++) {
                shape.add(StringUtils.parseCharToStringList(split[i]));
            }
            shapes.add(index, shape);
        }

        List<Triple<Integer, Integer, List<Integer>>> regions = new ArrayList<>();
        for (String line : blocks.getLast().split("\n")) {
            final Matcher regionMatcher = Utils.getMatcher(REGION_PATTERN, line);
            int width = Integer.parseInt(regionMatcher.group(1));
            int length = Integer.parseInt(regionMatcher.group(2));
            List<Integer> quantity = Stream.of(regionMatcher.group(3).split(" ")).map(Integer::parseInt).toList();
            regions.add(Triple.of(width, length, quantity));
        }

        return Pair.of(shapes, regions);
    }
}
