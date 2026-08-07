package practice_18_jul.string;

import java.util.Arrays;
import java.util.Comparator;

public class SortString {
    public static void main(String[] args) {
        String string="i love java do you";
        String [] array=string.split(" ");

        var result= Arrays.stream(array).sorted(Comparator.comparingInt(String::length));
        result.forEach(System.out::println);
    }
}
