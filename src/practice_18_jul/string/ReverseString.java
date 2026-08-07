package practice_18_jul.string;

public class ReverseString {
    public static void main(String[] args) {
        String str="udaypal";

        char[] array=str.toCharArray();

        for (int i =str.length()-1; i >=0 ; i--) {
            System.out.print(" ,"+str.charAt(i));
        }
    }
}
