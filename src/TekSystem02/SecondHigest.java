package TekSystem02;

public class SecondHigest {
    public static void main(String[] args) {
        int [] array={2,4,5,8,7,9};
    int higest=Integer.MIN_VALUE;
        int seconHigest=Integer.MIN_VALUE;


        for (int num:array){
            if(num>higest){
                seconHigest=higest;
                higest=num;
            }
            else if(num>seconHigest &&  num!=higest){
                seconHigest=num;
            }
        }System.out.println(seconHigest);
    }
}
