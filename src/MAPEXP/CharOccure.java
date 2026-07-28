package MAPEXP;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharOccure {
    public static void main(String[] args) {
        String str="abderqyabderqy";

       Map<Character,Long> res=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

     var result= res.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList();
        //var result= res.entrySet().stream().sorted(Map.Entry.comparingByKey()).filter(ch->ch.getValue()==1);
      System.out.println(result);
    }
}
