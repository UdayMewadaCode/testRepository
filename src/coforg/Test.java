package coforg;

public class Test {
    public static void main(String[] args) {
        //will raise clascast exception code will not compile
        // Child c= new Parant();

        Parant p=new Child();

     p.m();
    }
}
