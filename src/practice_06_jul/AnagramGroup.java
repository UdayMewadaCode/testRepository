package practice_06_jul;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class AnagramGroup {
    public static void main(String[] args) {
        String [] array={"eat","tea","ate","bat","tab","dog","god"};
        HashMap<String , List<String>>list= new HashMap<>();

        for(String str:array){

            char [] charArry=str.toCharArray();
            Arrays.sort(charArry);
            String key=new String(charArry);
              list.computeIfAbsent(key,k->new ArrayList<>()).add(str);


        }

        System.out.println(list.values());
    }
}
