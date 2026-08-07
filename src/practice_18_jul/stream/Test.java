package practice_18_jul.stream;


import java.util.Arrays;
import java.util.List;

class Test{
        public static void main(String[] args) {
            Employee e1=new Employee(10000,"Udaypal","angular dev");
            Employee e2=new Employee(12000,"Sunil","java dev");
            Employee e3=new Employee(12000,"Nitesh","react dev");
            Employee e4=new Employee(9000,"Moti","devops dev");
            List<Employee> list= Arrays.asList(e1,e2,e3,e4);
            List<String> result =  list.stream().filter(empp -> empp.salary() > 10000).map(name -> name.name()).toList();
             System.out.println(result);

        }
    }




