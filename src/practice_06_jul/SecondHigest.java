package practice_06_jul;

public class SecondHigest {
    public static void main(String[] args) {
        int [] numbers={9,7,8,6,5,4,1,2,3};
        int higest=Integer.MIN_VALUE;
        int secondHigest=Integer.MIN_VALUE;


        for (int num:numbers){
            if(num>higest){
                secondHigest=higest;
                higest=num;
            }

            else if (num>secondHigest && num!=higest) {
                secondHigest=num;
            }

        }
        System.out.println(secondHigest);

    }
}
