package TekSystem;

public class SumOfSubArray {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 5};
        int[] arr2 = {4, 3, 2, 1};

        System.out.println(isSumEqal(arr1)); // true
        System.out.println(isSumEqal(arr2)); // false

    }

    private static boolean isSumEqal(int[] array) {
     int toalSum=0;
        for(int num:array){
            toalSum+=num;
        }
        int prefixSum=0;
        for (int i = 0; i < array.length-1; i++) {
            prefixSum +=array[i];
           if(prefixSum==toalSum-prefixSum){
           return  true;


           }
        }
        return  false;
    }
}
