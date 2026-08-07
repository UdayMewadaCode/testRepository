package practice_18_jul.stream;

import java.util.Arrays;

public class ReduceTest {
    public static void main(String[] args) {
     //   String [] array={"ram","shyasm","balram","ganshyasm"};
int [] array={10,20,30,40};

       var result= Arrays.stream(array).reduce(5,Integer::sum);
       System.out.println(result);
    }
}
