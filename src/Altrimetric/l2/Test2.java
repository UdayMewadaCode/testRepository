package Altrimetric.l2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Test2 {
    //private int counter;

   // List<Integer> list=new ArrayList<>();

    private  volatile int counter;

    List<Integer> list=new CopyOnWriteArrayList<>();
    class examplec {
      //  public  synchronized void set() {
            public   void set() {
            counter++;
            list.add(counter);
        }
    }
}
