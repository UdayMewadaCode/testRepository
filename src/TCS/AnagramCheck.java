package TCS;

import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String str1 = "Listen";
        String str2 = "Silent";

        isAnaGram(str1, str2);
    }

    private static boolean isAnaGram(String str1, String str2) {

        str1 = str1.replaceAll("\\s+", "").toLowerCase();
        str2 = str2.replaceAll("\\s+", "").toLowerCase();

        // 2. Quick length check before doing heavier work
        if (str1.length() != str2.length()) {
            System.out.println("Strings are NOT anagrams");
            return false;
        }


        char[] strArray1 = str1.toCharArray();
        char[] strArray2 = str2.toCharArray();

        Arrays.sort(strArray1);
        Arrays.sort(strArray2);


        boolean isAnagram = Arrays.equals(strArray1, strArray2);


        if (isAnagram) {
            System.out.println("Strings are anagrams");
        } else {
            System.out.println("Strings are NOT anagrams");
        }

        return isAnagram;
    }
}