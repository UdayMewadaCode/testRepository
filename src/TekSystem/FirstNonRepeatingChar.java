package TekSystem;

import java.util.*;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String str="swishh";
        char c= nonReapeating(str);
        System.out.println(c);
    }

    private static char nonReapeating(String str) {

        Map<Character,Integer>map=new HashMap<>();
       for(char ch: str.toCharArray()){
           map.put(ch,map.getOrDefault(ch,0)+1);
       }
       for(char c:str.toCharArray()){
             if (map.get(c)==1){
         return c;
      }

       }
        return '\0';
    }
}
