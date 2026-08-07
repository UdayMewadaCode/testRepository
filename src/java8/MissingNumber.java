package java8;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MissingNumber {
    public static void main(String[] args) {
        int[] array={1, 2, 3, 5};
        int num=5;

         // System.out.println(findMissing(array,num));
         //missingNumberByStream();

      //  sorteElemtOfArray();
       // sortUsingStream();

        higestFromArray();
    }

    private static void higestFromArray() {
        int [] array={1,45,78,98,52,25,0};
        int maxNUm=Integer.MAX_VALUE;
        int SecondmaxNUm=Integer.MAX_VALUE;

    }

    private static void sortUsingStream() {
        int []array={2,10,8,6,4};
        var result=Arrays.stream(array).sorted();
        result.forEach(System.out::println);
    }

    private static void sorteElemtOfArray() {
    int []array={2,10,8,6,4};
    int n=array.length;
    int temp=0;
    for (int i = 0; i < n-1; i++) {
        for (int j = 0; j <n-1 ; j++) {
            if (array[j]>array[j+1]){
                temp=array[j];
                array[j]=array[j+1];
                array[j+1]=temp;
            }

        }
        }
    for (int num:array){
        System.out.println(num);
    }

    }

    private static void missingNumberByStream() {
        int[] array={1, 2, 3, 5};
        int n=4;
        int expactedSum=(n*(n+1)/2);
        var actulSum = Arrays.stream(array).sum();


        System.out.println(expactedSum-actulSum);

    }

    private static int findMissing(int [] numbrs,int num) {

        int expactedNumber=(num*(num+1))/2;
        int actualNum=0;
        for(int n:numbrs){
            actualNum += n;
        }


        return expactedNumber-actualNum;

    }
}
