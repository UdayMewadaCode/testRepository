package TekSystem;

import java.util.*;

public class AnagramGroup {
    public static void main(String[] args) {
        String [] array={"eat","tea","tan","ate","nat","bat"};
        Map<String, List<String>>map=new HashMap<>();

        for(String s:array){

            char [] charray=s.toCharArray();
            Arrays.sort(charray);
            String key=new String(charray);
            map.computeIfAbsent(key,k->new ArrayList<>()).add(s);

        }
        System.out.println(map.values());
    }
}
