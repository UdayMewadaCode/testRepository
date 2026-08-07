package java8.emp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SalaryFilter
{
    public static void main(String[] args) {
        //findFirstByMax();
        findSecondHigest();
    }

    private static void findSecondHigest() {

        List<Employee>list= Arrays.asList(new Employee(1,"uday",10000),
                new Employee(2,"ajay",11000),
                new Employee(3,"Vijay",15000),
                new Employee(4,"Sunil",9000)
        );

        var result=list.stream().map(Employee::getSalery).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(" find second by map"+result);
    }

    private static void findFirstByMax() {
        List<Employee>list= Arrays.asList(new Employee(1,"uday",10000),
                new Employee(2,"ajay",11000),
                new Employee(3,"Vijay",15000),
                new Employee(4,"Sunil",9000)
        );

        var result =list.stream().max(Comparator.comparing(Employee::getSalery));

        System.out.println(" find second by map "+result);
    }
}
