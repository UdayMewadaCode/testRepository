package practice_3_aug;

import java.util.HashSet;
import java.util.Set;

public class LogestSubString {
    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println(subString(str));
    }

    private static String subString(String str) {
        Set<Character>set= new HashSet<>();
        int left=0;
        int maxLength = 0;
        int maxStart=0;

        for (int right = 0; right < str.length(); right++) {
            while(set.contains(str.charAt(right))){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(right));
    if(right-left+1>maxLength){
    maxLength = right - left + 1;
    maxStart = left;
   }
}

        return  str.substring(maxStart,maxStart+maxLength);
    }

}

