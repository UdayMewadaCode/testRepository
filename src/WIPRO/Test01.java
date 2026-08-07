package WIPRO;

import java.util.LinkedHashSet;
import java.util.Set;

public class Test01 {

        public static void main(String[] args) {
            //Find the length of longest substring without repeating characters in O(n)
            // //time complexity.Input : abcdeaf Output 6 Explanation: bcdeaf
            // //is the longest substring without repeating characters
            Set<Character> seen = new LinkedHashSet<>();

            String str = "abcdeaf";
            int maxLength=0;

             int left=0;
            for (int right = 0; right <str.length() ; right++) {

                char currentChar = str.charAt(right);

                while (seen.contains(currentChar)) {
                    seen.remove(str.charAt(left));
                    left++;
                }
                seen.add(currentChar);


                maxLength = Math.max(maxLength, right - left + 1);




            }
            System.out.println("Input: " + str);
            System.out.println("Output: " + maxLength);

        }
    }

