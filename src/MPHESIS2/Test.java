package MPHESIS2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        String str="jkleeeaaci";
       StringBuilder buider= new StringBuilder();
        Map<Character,Long>map=new LinkedHashMap<>();

        map = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));

        map.forEach((key,value)->{
            if(value==1){
                buider.append(String.valueOf(key));
            }

           if(value>1){
               buider.append(String.valueOf(value));
           }
        });

        System.out.println(buider);
    }
}
