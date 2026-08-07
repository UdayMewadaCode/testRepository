package java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindtheSqure {
    public static void main(String[] args) {
        int [] numbers={1,2,3,4,5,6,7,8,9};
        List<Integer>list= Arrays.asList(1,2,3,4,5,6,7,8,9);


       var result= list.stream().filter(n->n%2==0).map(num->num*num).toList();
           result.forEach(System.out::println);

    }
}

