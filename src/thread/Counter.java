package thread;

public class Counter {

    public volatile int count=0;


    public void print() {
        System.out.println(Thread.currentThread().getName()+ " : "+ count);
        count++;

    }
}
