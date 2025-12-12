package org.bohverkill.adventofcode2025;

import org.bohverkill.models.Pair;
import org.bohverkill.utils.MathUtils;
import org.bohverkill.utils.Utils;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day11 {
    private static final String START1 = "you";
    private static final String START2 = "svr";
    private static final String END = "out";
    private static final Pattern DEVICE_PATTERN = Pattern.compile("^([a-z]{3}): (([a-z]{3} ?)+)$");

    static void main() {
//        final String name = "/2025/Day11_example";
//        final String name = "/2025/Day11_example2";
        final String name = "/2025/Day11_input";
        final Map<String, Device> deviceMap = new HashMap<>();
        Utils.getInputLines(name).forEach(s -> parse(deviceMap, s));
        task1(deviceMap);
        task2(deviceMap);
    }

    private static void parse(final Map<String, Device> deviceMap, String line) {
        final Matcher deviceMatcher = Utils.getMatcher(DEVICE_PATTERN, line);
        String name = deviceMatcher.group(1);
        String[] connectedTo = deviceMatcher.group(2).split(" ");

        Device device = deviceMap.computeIfAbsent(name, _ -> Device.of(name));
        for (String s : connectedTo) {
            device.attachedTo().add(deviceMap.computeIfAbsent(s, _ -> Device.of(s)));
        }
    }

    private static void task1(final Map<String, Device> deviceMap) {
        Device start = deviceMap.get(START1);
        Device end = deviceMap.get(END);

        Queue<QueueItem> queue = new ArrayDeque<>();
        queue.add(QueueItem.of(start));
        Set<Set<Device>> paths = new HashSet<>();
        while (!queue.isEmpty()) {
            QueueItem current = queue.remove();
            if (current.device().equals(end)) {
                paths.add(current.currentPath());
            } else {
                for (Device device : current.device().attachedTo()) {
                    Set<Device> currentPath = new HashSet<>(current.currentPath());
                    currentPath.add(device);
                    queue.add(QueueItem.of(device, currentPath));
                }
            }
        }

        System.out.println("Part 1: " + paths.size());
    }

    private static long traversPaths(Device current, Device end, final Map<Device, Long> cache) {
        if (current.equals(end)) {
            return 1;
        } else if (cache.containsKey(current)) {
            return cache.get(current);
        } else {
            long res = 0;
            for (Device device : current.attachedTo()) {
                res += traversPaths(device, end, cache);
            }
            cache.put(current, res);
            return res;
        }
    }

    private static void task2(final Map<String, Device> deviceMap) {
        final long reduce1 = Stream.of(Pair.of(START2, "fft"), Pair.of("fft", "dac"), Pair.of("dac", END)).mapToLong(pair -> traversPaths(deviceMap.get(pair.a()), deviceMap.get(pair.b()), new HashMap<>())).reduce(1, MathUtils::times);
        final long reduce2 = Stream.of(Pair.of(START2, "dac"), Pair.of("dac", "fft"), Pair.of("fft", END)).mapToLong(pair -> traversPaths(deviceMap.get(pair.a()), deviceMap.get(pair.b()), new HashMap<>())).reduce(1, MathUtils::times);

        System.out.println("Part 2: " + (reduce1 + reduce2));
    }

    // See https://dreampuf.github.io/GraphvizOnline/
    private static void printGraph(final Map<String, Device> deviceMap) {
        System.out.println("digraph G {");
         for (Device device: deviceMap.values()) {
             if (device.name().equals("dac") || device.name().equals("fft")) {
                 System.out.println(device.name() + " [color = green, style = filled]");
             }
             if (device.attachedTo().size() > 5) {
                 System.out.println(device.name() + " [color = red, style = filled]");
             } else {
                 System.out.println(device.name());
             }
         }

        for (Device device: deviceMap.values()) {
            System.out.println(device.name() + " -> {" + device.attachedTo().stream().map(Device::name).collect(Collectors.joining(" ")) + "}");
        }
        System.out.println("}");
    }

    private record Device(String name, List<Device> attachedTo) {
        public static Device of(String name, List<Device> attachedTo) {
            return new Device(name, attachedTo);
        }

        public static Device of(String name) {
            return of(name, new ArrayList<>());
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Device device = (Device) o;
            return Objects.equals(name, device.name);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(name);
        }

        @Override
        public String toString() {
            return "Device{" +
                    "name='" + name + '\'' +
                    ", attachedTo='" + attachedTo.stream().map(Device::name).collect(Collectors.joining(",")) + '\'' +
                    '}';
        }
    }

    private record QueueItem(Device device, Set<Device> currentPath) {
        public static QueueItem of(Device device, Set<Device> currentPath) {
            return new QueueItem(device, currentPath);
        }

        public static QueueItem of(Device device) {
            return of(device, new HashSet<>(List.of(device)));
        }


    }
}
