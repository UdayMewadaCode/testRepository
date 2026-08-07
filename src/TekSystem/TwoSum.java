package TekSystem;

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int [] array={1,2,3,6,5,4,7,8};
        int target=4;

       int [] result= sumofTwo(array,target);
       System.out.println(result[0]+" "+result[1]);
    }

    private static int[] sumofTwo(int[] array, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();

        for (int i = 0; i < array.length; i++) {
            int complement = target - array[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            map.put(array[i],i);
        }

        return new int[]{-1, -1};
    }
}
