package TekSystem;

import java.util.HashSet;
import java.util.Map;

public class LOgestSubString {
    public static void main(String[] args) {
        String str="abcabbc";
      String result=  logestSubString(str);
      System.out.println(result);
    }

    private static String logestSubString(String str) {
        HashSet<Character>set=new HashSet<>();
        int maxLan=0;
        int maxStart=0;
        int left=0;

        for (int right = 0; right < str.length(); right++) {
         while(set.contains(str.charAt(right))){
         set.remove(str.charAt(left));
         left++;
         }
         set.add(str.charAt(right));
       if(right-left+1>maxLan){
         maxLan=right-left+1;
         maxStart=left;
          }
        }

        return str.substring(maxStart,maxStart+maxLan);
    }
}
