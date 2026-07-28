package PR1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Test{
    public static void main(String[] args) {
        Employee e1=new Employee(10000,"Uday");
        Employee e2=new Employee(11000,"SUnil");
        Employee e3=new Employee(9000,"Abhi");
        Employee e4=new Employee(10000,"Rahul");
        Employee e5=new Employee(12000,"BulBUl");

        List<Employee> list= Arrays.asList(e1,e2,e3,e4,e5);




         list.stream().filter(e->e.getSalery()>10000).sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);





    }
}
