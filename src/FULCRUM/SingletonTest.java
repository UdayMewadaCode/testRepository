package FULCRUM;

import DESIGN_PATTERN.singleton.Singleton;

public class SingletonTest {
    public static void main(String[] args) {
       testWithoutThread();
       testWithThread();
    }

    private static void testWithThread() {

    Runnable task=()->{
        Singleton instance=Singleton.getInstance();
       System.out.println(Thread.currentThread().getName()+">"+instance.hashCode());

    };
    Thread t1=new Thread(task,"thread -1");
    Thread t2=new Thread(task,"thread -2");
    t1.start();
    t2.start();

    }

    private static void testWithoutThread() {
        Singleton s1= Singleton.getInstance();
        Singleton s2= Singleton.getInstance();

        System.out.println(s1.hashCode() +"\n"+ s2.hashCode());
    }
}
