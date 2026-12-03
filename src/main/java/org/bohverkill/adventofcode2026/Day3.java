package org.bohverkill.adventofcode2026;


import org.bohverkill.utils.Utils;

import java.util.List;

public class Day3 {

    static void main(String[] args) {
//        final String name = "/2026/Day3_example";
        final String name = "/2026/Day3_input";
        List<List<Boolean>> input = Utils.getInputLines(name).map(s -> s.chars().mapToObj(c -> parse((char) c)).toList()).toList();

        int part1 = part1(input);
        System.out.println("Part 1: " + part1);

        int part2 = part2(input);
        System.out.println("Part 2: " + part2);
    }

    private static int part1(List<List<Boolean>> input) {
        int count = 0;
        for (int i = 0; i < input.size(); i++) {
            List<Boolean> booleans = input.get(i);
            for (int j = 0; j < booleans.size(); j++) {
                boolean b = booleans.get(j);
                if (b) {
                    for (int k = 1; k < Math.min(input.size() - i, booleans.size() - j); k++) {
                        if (Boolean.TRUE.equals(input.get(i + k).get(j)) && Boolean.TRUE.equals(input.get(i).get(j + k)) && Boolean.TRUE.equals(input.get(i + k).get(j + k))) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

    private static int part2(List<List<Boolean>> input) {
        int count = 0;
        for (int i = 0; i < input.size(); i++) {
            List<Boolean> booleans = input.get(i);
            for (int j = 0; j < booleans.size(); j++) {
                boolean b = booleans.get(j);
                if (b) {
                    for (int k = 1; k < Math.min(input.size() - i, booleans.size() - j); k++) {
                        for (int l = 0; l < Math.min(input.size(), booleans.size()); l++) {
                            if (j - l >= 0 && i + l < input.size() && i + k + l < input.size() && j + k - l >= 0) {
                                if (Boolean.TRUE.equals(input.get(i + k).get(j - l)) && Boolean.TRUE.equals(input.get(i + l).get(j + k)) && Boolean.TRUE.equals(input.get(i + k + l).get(j + k - l))) {
                                    count++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    private static boolean parse(char c) {
        if (c == '.') {
            return false;
        } else if (c == '#') {
            return true;
        } else {
            throw new IllegalStateException("Illegal char: " + c);
        }
    }
}