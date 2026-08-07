package practice_18_jul.string;

import java.util.HashMap;
import java.util.Map;

public class charOccreString {

    public static void main(String[] args) {
        String str="udaypal";
   Map<Character,Integer> hashMap= new HashMap<>();

   for (char ch:str.toCharArray()){
       hashMap.put(ch,hashMap.getOrDefault(ch,0)+1);

   }

   hashMap.forEach((key,value)->{
       System.out.println(key+"::"+value);
   });
    }
}
