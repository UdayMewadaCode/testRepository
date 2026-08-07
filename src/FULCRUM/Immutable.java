package FULCRUM;

public class Immutable {
    public static void main(String[] args) {
        int id=10;
        String str="test";
        ImmutableTest s1= new ImmutableTest(id,str);
        id=11;
        str="test2";

        System.out.println(s1);


    }
}
