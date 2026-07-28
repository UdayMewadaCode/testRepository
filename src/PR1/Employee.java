package PR1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Employee {
    int salery;
    String name;

    public Employee(int salery, String name) {
        this.salery = salery;
        this.name = name;
    }

    public int getSalery() {
        return salery;
    }

    public void setSalery(int salery) {
        this.salery = salery;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "salery=" + salery +
                ", name='" + name + '\'' +
                '}';
    }
}
