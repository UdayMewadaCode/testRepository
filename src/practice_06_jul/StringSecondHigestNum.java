package practice_06_jul;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

public class StringSecondHigestNum {
    public static void main(String[] args) {
        int [] array={8,7,9,4,6,5,1,3,2};

        var result= Arrays.stream(array).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed()).skip(1).findFirst();

        System.out.println(result);
    }
}
