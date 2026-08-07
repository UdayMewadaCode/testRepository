package ALT2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        //Given an integer array nums and an integer k, return the k most frequent elements
        //Input: nums = [1,1,1,2,2,3] , k=2
        //Output : [1,2]

        int [] array={1,1,1,2,2,3};
        List<Integer>list=new ArrayList<>();
        Map<Integer,Integer>map= new HashMap<>();


       var result= Arrays.stream(array).mapToObj(num->num).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
       var finalresult= result.entrySet().stream().limit(2).toList();

        System.out.println(finalresult);

        /*for (int num:array){
            map.put(num,map.getOrDefault(num ,0)+1);
        }

        map.forEach((key,value)->{
            if(value>=2){
                list.add(key);

            }
        });
        System.out.println(list);*/
    }
}
