package FULCRUM;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCHar {
    public static void main(String[] args) {
        String str="swwishh";

        Map<Character, Long> charCount=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

      var result=  charCount.entrySet().stream().filter(entry->entry.getValue()==1).map(Map.Entry::getKey).findFirst();

      System.out.println(result.orElse(null));
    }
}
