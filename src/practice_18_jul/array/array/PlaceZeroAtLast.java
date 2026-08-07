package practice_18_jul.array.array;

import java.util.Arrays;

public class PlaceZeroAtLast {
    public static void main(String[] args) {
        int []array={0,7,0,8,5,0,6};

       int index=0;
        for (int i = 0; i <array.length ; i++) {

            if (array[i]!=0){
                array[index]=array[i];
                index++;

            }
        }
        for (int i = index; i <array.length; i++) {
            array[i]=0;
        }

        System.out.print(Arrays.toString(array));
    }
}
