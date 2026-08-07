package practice_06_jul;

public class Palindrom {
    public static void main(String[] args) {
        String str="abc";
        boolean result=isPalindrom(str);
System.out.println(result);
    }

    private static  boolean isPalindrom(String str) {
    int right=str.length()-1;
        int left=0;


            while (left<right){
                if(str.charAt(right)!=str.charAt(left)){
                    return false;
                }
                left++;
                right--;


        }
        return true;
    }
}
