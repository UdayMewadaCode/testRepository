package coforg;

import java.util.HashMap;
import java.util.Map;

public class Test3HashMap {
    public static void main(String[] args) {
        Map<Integer,String>map= new HashMap<>();

        map.put(1,"10");
        map.put(1,"20");
        System.out.println(map.size());
        System.out.println(map.get(1));

    }
}
