package LeedCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDUplicatedicesAray {
    public static void main(String[] args) {
        String s1="abdggda";
        String s2="abdgggda";

        removeChar(s1,s2);
    }

    private static  List<Integer>  removeChar(String s1, String s2) {
        List<Integer> list = new ArrayList<>();
        List<Character>charList=new ArrayList<>();
        char []str1=s1.toCharArray();
        char []str2=s2.toCharArray();


         for(char ch:s2.toCharArray()){
                charList.add(ch);
         }

            for (int i = 0; i < s2.length()-1; i++) {
                charList.remove(str2[i]);

        }


    System.out.println(charList);
    return  list;
    }
}
