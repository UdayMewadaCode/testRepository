package HAPPIESTMIND;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test01 {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(21, 3, 56, 8, 7, 8, 9);
        List<String> list2 = Arrays.asList("a", "f", "g", "y", "u", "w", "n");

        // Convert both lists to String streams before merging
        List<String> joinList = Stream.concat(
                list1.stream().map(Object::toString),
                list2.stream()
        ).toList();

        // Map key is now String, NOT Object
        Map<String, Long> res = joinList.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // Sorting by key now works effortlessly!
        List<Map.Entry<String, Long>> sortedEntries = res.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .toList();

        sortedEntries.forEach(System.out::println);
    }
}