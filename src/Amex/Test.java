package Amex;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int [] array1={1,2,3,0,0,0};
        int n=3;
        int [] array2={2,5,6,};
        int m=3;

        //op/ array1 will element
        //[1,2,2,3,5,6]

        int [] resultArray=new int[n+m];
        int index=0;

        for(int num:array1){
           if(num!=0){
               resultArray[index]=num;
               index++;
           }
        }
        int temp=0;
        for (int i = index; temp <array2.length ; i++) {
               resultArray[i]=array2[temp];
               temp++;
        }

        Arrays.sort(resultArray);
        //nLogn

    }
}
