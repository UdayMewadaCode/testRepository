package java8.emp;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringFilter {
    public static void main(String[] args) {
       // uniqString();
      //stringOccur();
      //toUpperCaseConvert();
     // findStringWithPal();
    //joinStringwithFlatMap();
        exampleParallelStrim();

    }

    private static void exampleParallelStrim() {
    }

    private static void joinStringwithFlatMap() {
   String str1="may Name";
   String str2="is Ustad";

var result =   Stream.concat(str1.chars().mapToObj(c->String.valueOf((char)c)),
                      str2.chars().mapToObj(c->String.valueOf((char)c)))
                              .collect(Collectors.joining());
System.out.println(result);
        }

    private static void findStringWithPal() {
        List<String>list= Arrays.asList("udaypal","mewada","Aarush","paljagat","mewada");
        var result =list.stream().filter(string ->string.contains("pal")).collect(Collectors.toList());
        result.forEach(System.out::println);
    }

    private static void toUpperCaseConvert() {
        List<String>list= Arrays.asList("uday","pal","mewada","Aarush","pal","mewada");
        var result = list.stream().map(String ::toUpperCase);
        result.forEach(System.out::println);
    }

    private static void stringOccur() {
        List<String>list= Arrays.asList("uday","pal","mewada","Aarush","pal","mewada");

        var result=list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        result.forEach((key,value)->{
            System.out.println(key+" :"+value);
        });
    }

    private static void uniqString() {
        List<String>list= Arrays.asList("uday","pal","mewada","Aarush","pal","mewada");

        var result=list.stream().distinct();
        result.forEach(System.out::println);
        //System.out.println(result);
    }
}
