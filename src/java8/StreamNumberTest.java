package java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamNumberTest {
    public static void main(String[] args) {
         //sortedInt();
         //sortString();
         //sortingStringONLength();
         //joinTwoListString();
           //stringOccurence();
         //  test();
           firtNonRepeatingChar();
    }

    private static void firtNonRepeatingChar() {
        String str ="swiss";
       Set<Character>hasSet=new LinkedHashSet<>();

       for(char ch :str.toCharArray()){
           hasSet.add(ch);
       }

       var result =hasSet.stream().skip(1).findFirst();
        System.out.println(result);
    }

    private static void test() {
        int i=5;
        long j=6;
        //i=i+j;
        i+=j;
        //System.out.println();
    }

    private static void stringOccurence() {

        String sentence = "i love java i love java i love java and my self";

       var result =Arrays.stream(sentence.split("\\s+")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

       result.forEach((key,value)->{
           System.out.println(key+" : "+value);
       });
    }

    private static void joinTwoListString() {
   List<String>list1=Arrays.asList("i" ,"love","india");
        List<String>list2=Arrays.asList("my" ,"name ","is","uday");
    var result= Stream.concat(list1.stream(),list2.stream()).toList().stream().sorted();

    result.forEach(System.out::println);

    }

    private static void sortingStringONLength() {

    List<String> list=Arrays.asList("Ram","GGram","Graamaa","Gram");

    var result=list.stream().sorted(Comparator.comparing(String:: length));

    result.forEach(System.out::println);
    }

    private static void sortString() {

        String [] string={"a","f","e","h","b",};

        var result =Arrays.stream(string).sorted();

        result.forEach(System. out::println);

    }

    private static void sortedInt() {
        int []numbers={10,20,30,45,54,78,9};

        var result =Arrays.stream(numbers).boxed().sorted();
        System.out.println("sorted 01");
        result.forEach(System.out::println);
        System.out.println("sorted 01 desanding");

        var result2 =Arrays.stream(numbers).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed());

        System.out.println("sorted 02");
        result2.forEach(System.out::println);
    }
}
