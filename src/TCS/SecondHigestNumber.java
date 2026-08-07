package TCS;

public class SecondHigestNumber {
    public static void main(String[] args) {
        int []array={7,5,4,8,9,2,10};
        int higestNumber=Integer.MIN_VALUE;
        int SecondHigestNumber=Integer.MIN_VALUE;

        for(int num:array){
     if(num>higestNumber){
         SecondHigestNumber=higestNumber;
         higestNumber=num;
       }
     else if(num>SecondHigestNumber && num !=higestNumber) {
             SecondHigestNumber=num;
        }

      }
        System.out.println(SecondHigestNumber);


    }
}
