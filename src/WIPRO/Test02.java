package WIPRO;

import java.util.*;

public class Test02 {
    public static void main(String[] args) {

        //Group anagrams together
        //Input: [ate, eat, tae, nat, ant, cat, bat]
        //Output: [[ate, eat, tae], [nat, ant], [cat], [bat]]

        Map<String, List<String>>anagramMap = new HashMap<>();

       String [] array={"ate", "eat", "tae", "nat", "ant", "cat", "bat"};

       for(String str:array){
           char[]charArray=str.toCharArray();
           Arrays.sort(charArray);
           String key = new String(charArray);
           if(!anagramMap.containsKey(key)){
               anagramMap.put(key, new ArrayList<>());
           }
           anagramMap.get(key).add(str);
       }

       List<List<String>>groupAnagram= new ArrayList<>(anagramMap.values());
        System.out.println("Output: " + groupAnagram);

    }
}
