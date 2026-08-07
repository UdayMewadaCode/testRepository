package practice_18_jul.array.array;

import java.util.Arrays;

public class RotateArray {
    public static void main(String[] args) {
        int [] array={2,4,6,8,10,12};

        int k=3;
        roatateArray(array, 0, k);
       System.out.println(Arrays.toString(array));
    }

    private static void roatateArray(int[] array, int left, int right) {


            while(left<right){
                int temp=array[left];
                array[left]=array[right];
                array[right]=temp;
                left++;
                right--;

        }
    }
}
