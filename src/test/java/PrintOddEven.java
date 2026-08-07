package test.java;

public class PrintOddEven {

    private int count = 0;
    private final int LIMIT = 10;

    public void printEven() {
        synchronized (this) {
            while (count <= LIMIT) {
                // If count is Odd, this thread (Even) must wait
                while (count % 2 != 0 && count <= LIMIT) {
                    try { wait(); } catch (InterruptedException e) {}
                }

                if (count <= LIMIT) {
                    System.out.println(Thread.currentThread().getName() + " Even: " + count);
                    count++;
                    notify(); // Wake up the Odd thread
                }
            }
        }
    }

    public void printOdd() {
        synchronized (this) {
            while (count <= LIMIT) {
                // If count is Even, this thread (Odd) must wait
                while (count % 2 == 0 && count <= LIMIT) {
                    try { wait(); } catch (InterruptedException e) {}
                }

                if (count <= LIMIT) {
                    System.out.println(Thread.currentThread().getName() + " Odd: " + count);
                    count++;
                    notify(); // Wake up the Even thread
                }
            }
        }
    }

    public static void main(String[] args) {
        PrintOddEven resource = new PrintOddEven();
        Thread t1 = new Thread(resource::printEven, "Thread-Even");
        Thread t2 = new Thread(resource::printOdd, "Thread-Odd");

        t1.start();
        t2.start();
    }
}