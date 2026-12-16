package lab4;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamTasks {

    public static double average(List<Integer> list) {
        return list.stream().mapToInt(Integer::intValue).average().orElse(0);
    }

    public static List<String> upperWithPrefix(List<String> list) {
        return list.stream().map(s -> "_new_" + s.toUpperCase()).collect(Collectors.toList());
    }

    public static List<Integer> uniqueSquares(List<Integer> list) {
        return list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(e -> e.getKey() * e.getKey())
                .collect(Collectors.toList());
    }

    public static <T> T last(Collection<T> c) {
        return c.stream().reduce((a, b) -> b)
                .orElseThrow(() -> new IllegalStateException("empty"));
    }

    public static int sumEven(int[] a) {
        return Arrays.stream(a).filter(x -> x % 2 == 0).sum();
    }

    public static Map<Character, String> toMap(List<String> list) {
        return list.stream().collect(Collectors.toMap(s -> s.charAt(0), s -> s.substring(1)));
    }
}