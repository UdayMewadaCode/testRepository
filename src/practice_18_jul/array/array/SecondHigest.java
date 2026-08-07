package practice_18_jul.array.array;

public class SecondHigest {
    public static void main(String[] args) {
        int [] array={4,5,7,1,6,8,9,1};
        int secondHIgest=Integer.MIN_VALUE;
        int higesht=Integer.MIN_VALUE;

      for(int num:array){
          if (num > higesht) {
              secondHIgest=higesht;
              higesht=num;
          } else if (num>secondHIgest&&num!=higesht) {
              secondHIgest=num;
          }
      }
        System.out.println(secondHIgest);

    }
}
