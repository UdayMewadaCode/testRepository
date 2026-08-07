package DESIGN_PATTERN.singleton;

import java.io.ObjectStreamException;
import java.io.Serializable;

public class Singleton implements  Cloneable, Serializable {
    public  static volatile  Singleton instance = null;

    private Singleton() {
        this.instance = instance;
    }


    public static Singleton getInstance(){
        synchronized (Singleton.class){
        if( instance==null) {

            instance = new Singleton();
            }
        }
        return instance;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw  new CloneNotSupportedException("Cloneing is not allow");
    }

    protected Object readResolve() throws ObjectStreamException{
        return instance;
    }

}
