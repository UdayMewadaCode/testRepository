package practice_18_jul.stream;

import java.util.ArrayList;
import java.util.List;

public class StartWith {
    public static void main(String[] args) {
        List<String>list= new ArrayList<>();
        list.add("ram");
        list.add("shyam");
        list.add("ghanshyam");
        list.add("bittua");


      var result=  list.stream().filter(string->string.startsWith("s")).toList();

      System.out.println(result);

    }
}
