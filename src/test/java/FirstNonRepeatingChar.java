package test.java;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
       System.out.println( getNonRepChar());
}

    private static Character getNonRepChar() {
        String str="swiss";
        Map<Character,Integer>map=new LinkedHashMap<>();

        for (char c:str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for (Map.Entry<Character,Integer>entry:map.entrySet()){
            if (entry.getValue()==1)
                return entry.getKey();
        }

        return '0';
    }
    }
