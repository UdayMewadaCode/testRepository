package practice_18_jul.array.array;

import java.util.Arrays;

public class SortAaray {
    public static void main(String[] args) {
        int []array={2,5,7,9,4,6,8,2};

        for (int i = 0; i < array.length-1; i++) {
            for (int j = 0; j < array.length-1-i ; j++) {
                int temp=0;

                if(array[j]>array[j+1]){
                    temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
        System.out.print(Arrays.toString(array));
    }
}
