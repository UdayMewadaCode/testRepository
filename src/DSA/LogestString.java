package DSA;

import java.util.HashSet;
import java.util.Set;

public class LogestString {
    public static void main(String[] args) {
        String string = "abcabcbb";
        System.out.println(logestString(string));
    }

    private static int logestString(String string) {
    Set<Character>hasSet=new HashSet<>();
        int left =0;
    int maxLangth=0;

    for (int right=0;right<string.length();right++){
        while(hasSet.contains(string.charAt(right))){
            hasSet.remove(string.charAt(left));
            left++;
        }


        hasSet.add(string.charAt(right));
        maxLangth=Math.max(maxLangth,right-left+1);
    }
    return maxLangth;
    }

}
