package coforg;

public class ThreadExample {
     int counter=0;

    public static void main(String[] args) {
        Runnable task=()->{
            System.out.println("hi from thred"+Thread.currentThread().getName());
        };
        Thread t1 =new Thread(task);
        Thread t2 =new Thread(task);
        Thread t3 =new Thread(task);
        Thread t4 =new Thread(task);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
