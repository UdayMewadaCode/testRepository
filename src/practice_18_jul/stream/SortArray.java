package practice_18_jul.stream;

import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int [] array={5,2,1,7,9,4,6,5,2,1};

        var result= Arrays.stream(array).sorted();

        System.out.println(Arrays.toString(result.toArray()));
    }
}
