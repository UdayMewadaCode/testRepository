package com.test.altrimerik;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Test {
	public static void main(String[] args) {

		List<Employee> list = Arrays.asList(new Employee(101, "Uday", 11000), new Employee(102, "Ram", 12000),
				new Employee(103, "Sunita", 11000), new Employee(104, "Kavita", 13000),
				new Employee(105, "Raja", 9000));

		Optional<Double> findFirst = list.stream().map(Employee::getSalery).distinct().sorted(Comparator.reverseOrder())
				.skip(1).findFirst();
		System.out.println(findFirst);

	}
}
