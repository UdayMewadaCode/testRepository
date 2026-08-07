package YASH;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        int [] araay = {15,2,4,8,9,5,10,23};
         int   target = 23;
        List<Integer>output=new ArrayList<>();
      //  output = [1,4]
        int sum=0;
        int index=0;
       for(int num:araay){
           if(sum <= target){

               sum +=num;
               output.add(index);

              }
           index++;
         }

          System.out.println(output.get(0)+" :"+output.indexOf(output.size()-1));
        }

}
