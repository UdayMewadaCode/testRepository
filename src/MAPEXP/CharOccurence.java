package MAPEXP;

import java.util.function.Function;
import java.util.stream.Collectors;

public class CharOccurence {
    public static void main(String[] args) {
        String str="UDAYPAL";


       var result= str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

       result.forEach((k,v)->{
           System.out.println(k+"::"+v);
       });

    }
}
