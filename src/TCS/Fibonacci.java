package TCS;

public class Fibonacci {
    public static void main(String[] args) {
        int num=5;
        var result =fibonacciRecursive(num);
        System.out.print(result);
    }

    private static int fibonacciRecursive(int n) {
      if(n<=1){
    return  n;
}
    return  fibonacciRecursive(n-1)+fibonacciRecursive(n-2);
    }
}
