package YASH;

import java.util.stream.Collectors;

public class RemoveSpecitialChar {
    public static void main(String[] args) {
        String str="i ^%^&%&%&love*(*&(* java&*^*&()";

       var result= str.chars().filter(s->Character.isLetterOrDigit(s)).mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining());

       System.out.println(result);
    }
}
