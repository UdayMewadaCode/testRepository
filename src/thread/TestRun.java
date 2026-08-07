package thread;

public class TestRun {

    public static void main(String[] args) {
        Counter count = new Counter();

        Runnable task=()-> {
         for (int i=0; i<=5;i++){
             count.print();
         }
        };

        Thread t1= new Thread(task ,"thread-1");
        Thread t2= new Thread(task ,"thread-2");

    t1.start();
    t2.start();
    }
}
