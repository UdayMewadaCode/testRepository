package practice_18_jul.stream;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharOccurence {
    public static void main(String[] args) {
        String str="udaypalmewada";


        Map<Character,Long>map = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        map.entrySet().stream().forEach(System.out::println);
    }
}
