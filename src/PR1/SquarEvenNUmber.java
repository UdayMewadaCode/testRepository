package PR1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SquarEvenNUmber {
    public static void main(String[] args) {
      // findTheEvenSqure();
      //  findEven();
     findTheUniq();
    }

    private static void findTheUniq() {
        int[]array={1,2,3,4,5,6,4,5,6};

        var result=Arrays.stream(array).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
           result.entrySet().stream().map(entry->entry.getValue()==1);

    }

    private static void findEven() {
        int[]array={1,2,3,4,5,6};
        var result=Arrays.stream(array).filter(num->num%2==0);
        result.forEach(System.out::println);
    }

    private static void findTheEvenSqure() {
        int[]array={1,2,3,4,5,6};

        var result=Arrays.stream(array).filter(n->n%2==0).map(n->(n*n));
        result.forEach(System.out::println);
    }
}
