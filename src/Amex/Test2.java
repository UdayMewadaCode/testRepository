package Amex;

public class Test2 {
    public static void main(String[] args) {
        int [] array= {1,2,3,4,5};
        //int [] array= {5,4,3,2,1};
    int [] array2={1,5,6,4};
    int temp=0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j <array.length; j++) {
                if(array[j]>array[j+1]){
                    temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                    i++;
                    j--;

                }
            }
        }

        }
        // 5,2,3,4,1
       //5,4,3,2,1



}
