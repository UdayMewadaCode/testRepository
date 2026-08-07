package practice_18_jul.array.array;

public class SumOfTwo {
    public static void main(String[] args) {
        int [] array={1,8,3,4,10,6,};
        int target=7;

        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j < array.length-1; j++) {
                if (array[i]+array[j]==target){
                    System.out.println(array[i]+"::"+array[j]);
                }
            }
        }
    }
}
