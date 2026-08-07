package test.java;

import java.util.LinkedHashMap;
import java.util.Map;

public class nonReapiting {
    public static void main(String[] args) {
String str="aabbbcde";

        Map<Character,Integer>map=new LinkedHashMap<>();

        for(char ch:str.toCharArray()){
          map.put(ch,map.getOrDefault(ch,0)+1);
        }

        var result=map.entrySet().
                stream()
                .filter(entry->entry.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println(result);

    }
}
