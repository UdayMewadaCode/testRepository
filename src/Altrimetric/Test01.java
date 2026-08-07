package Altrimetric;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test01 {
    //
    //Count of each character
    //Remove the duplicates and reverse a final string

    public static void main(String[] args) {
        String s = "zvcxzznbmnbcx";
        var result = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        result.forEach((key, value) -> {
            System.out.println(key + "::" + value);
        });

        System.out.println("===================================");


        Stream<Map.Entry<Character, Long>> uniqString = result.entrySet().stream().filter(entry -> entry.getValue() == 1);

        uniqString.forEach(System.out::println);

        var revStr = uniqString.sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        revStr.forEach(System.out::println);


    }

}
