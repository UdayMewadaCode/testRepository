package LeedCode;

import java.util.Arrays;

public class ReverseInt {
    public static void main(String[] args) {
        int result=res(-123);
        System.out.println(result);
    }

    private static int res(int i) {
        int reverse=0;
        while(i!=0){
            int  digit=i%10;
            reverse=reverse*10+digit;
            i /= 10;
        }
        return reverse;
    }
}
