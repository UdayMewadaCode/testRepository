package practice_3_aug;

import java.util.HashSet;

public class LongestString2 {
    public static void main(String[] args) {
        String str=checkSubString("aabbcc");
        System.out.println(str);
    }

    private static String checkSubString(String str) {
        int left=0;
        int maxLen=0;
        int maxStart=0;
        HashSet<Character>set=new HashSet<>();

        for (int right = 0; right < str.length(); right++) {
            while(set.contains(str.charAt(right))){
                set.remove(str.charAt(left));
                left++;
            }

            set.add(str.charAt(right));
            if(right-left+1>maxLen){
                maxLen = right - left + 1;
                maxStart=left;
            }

        }


   return str.substring(maxStart,maxStart+maxLen);
    }
}
