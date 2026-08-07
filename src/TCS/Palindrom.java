package TCS;

public class Palindrom {
    public static void main(String[] args) {
        String str="abc";
       isPelindrom(str);
    }

    private static void isPelindrom(String str) {

        char [] array=str.toCharArray();
        int left=0;
        int right=array.length-1;

        boolean isPanadrom= true;
        while (left<right){
            if(array[left]!=array[right]){
                isPanadrom=false;
                break;
            }
            left++;
            right--;
        }
        if(isPanadrom){
            System.out.print("given input is pelindrom");
        }
        else {
            System.out.print("given input is not  pelindrom");
        }
    }
}
