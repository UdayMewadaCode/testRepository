package test.java;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Duplicate {
    public static void main(String[] args) {
       // findtheDuplicateString();
        findtheLongestString();
    }

    private static void findtheLongestString() {
        String str="udaypal mewada udaypal mewada rajput raj";
        String [] strArray=str.split(" ");

      var result =  Arrays.stream(strArray).max(Comparator.comparingInt(String::length));
      System.out.println(result);
    }

    private static void findtheDuplicateString() {

        String str="udaypal mewada udaypal mewada rajput";
        String [] strArray=str.split(" ");

        var result =Arrays.stream(strArray)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        result.forEach((key, value) -> {
            if(value>1){
                System.out.println(key + "::" + value);
            }
        });
    }
}
