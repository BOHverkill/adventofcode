package org.bohverkill.adventofcode2026;

import org.bohverkill.utils.CollectionUtils;
import org.bohverkill.utils.Utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day2 {

    static void main(String[] args) {
//        final String name = "/2026/Day2_example";
        final String name = "/2026/Day2_input";
        List<Waypoint> waypoints = Stream.concat(Stream.of(Waypoint.RED), Utils.getInputSplit(name, "").map(Waypoint::parse)).toList();

        int part1 = CollectionUtils.pairs(waypoints).stream().mapToInt(w -> part1(w.a(), w.b())).sum();

        System.out.println("Part 1: " + part1);


        int part2 = part2(waypoints);
        System.out.println("Part 2: " + part2);
    }

    private static int part1(Waypoint currWaypoint, Waypoint nextWaypoint) {
        int curr = currWaypoint.ordinal();
        int next = nextWaypoint.ordinal();
        if (curr == next) {
            return 6;
        } else if (curr < next) {
            return next - curr;
        } else {
            return (next + 6) - curr;
        }
    }

    private static int part2(List<Waypoint> waypoints) {
        Map<Waypoint, Long> count = new HashMap<>(waypoints.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));
        int out = 0;
        Waypoint curr = waypoints.getFirst();
        while (true) {
            long l = count.get(curr) - 1;
            Waypoint next = null;
            if (l == 0) {
                count.remove(curr);
                if (count.isEmpty()) {
                    break;
                }
                for (int i = 1; i < Waypoint.values().length; i++) {
                    next = Waypoint.values()[Math.floorMod(curr.ordinal() - i, Waypoint.values().length)];
                    if (count.containsKey(next)) {
                        break;
                    } else {
                        next = null;
                    }
                }
            } else {
                count.replace(curr, l);
                next = curr;
            }
            out += part1(curr, next);
            curr = next;
        }
        return out;
    }

    private enum Waypoint {
        RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET;

        private static Waypoint parse(String waypoint) {
            return switch (waypoint.trim()) {
                case "r" -> RED;
                case "o" -> ORANGE;
                case "y" -> YELLOW;
                case "g" -> GREEN;
                case "b" -> BLUE;
                case "v" -> VIOLET;
                default -> throw new IllegalStateException("Unexpected value: " + waypoint);
            };
        }
    }
}