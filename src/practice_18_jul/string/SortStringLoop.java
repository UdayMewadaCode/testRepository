package practice_18_jul.string;

import java.util.Arrays;

public class SortStringLoop {
    public static void main(String[] args) {
        String string="i love java do you";
        String [] array=string.split(" ");

        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j < array.length-1-i ; j++) {
                if(array[j].length()>array[j+1].length()){
                    String temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(array));
    }
}
