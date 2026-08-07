package practice_18_jul.stream;

import java.util.Arrays;

public class FindOddSum {
    public static void main(String[] args) {
        int [] array={2,4,6,8,1,3,5};

        var result= Arrays.stream(array).filter(num->num%2==0).sum();
        System.out.println("Even Sum : "+result);
        var oddSum= Arrays.stream(array).filter(num->num%2!=0).sum();
        System.out.println("odd Sum : "+oddSum);
    }
}
