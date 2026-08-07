package com.test.capg;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Stream {

	public static void main(String[] args) {
		// sortArray();

		// findFirst();

		//longestString();
		//thirdLogestString();
		//findUniq();
		
		//wordOccurence();

	}

	private static void wordOccurence() {
		String str="I love india i love india";
		
		String[]array=str.split(" ");
		Map<String, Long>maplist=Arrays.stream(array).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		maplist.forEach((key,value)->{
			System.out.println(key+"::"+value);
		});
	}

	private static void findUniq() {
		List<Integer>numbers=Arrays.asList(10,12,4,5,87,88,88,99,99);
		java.util.stream.Stream<Integer> distinct = numbers.stream().sorted().distinct();
		distinct.forEach(System.out::println);
		
	}

	private static void thirdLogestString() {
		List<String>list=Arrays.asList("Ram", "Shyam", "Jay", "Jagdish", "Jangdhiswaran");
		
		Optional<String>largest=list.stream().sorted(Comparator.comparingInt(String::length)).distinct().skip(2).findFirst();
		System.out.println(largest.toString());
		//largest.forEach(System.out::println);
		
	}

	private static void longestString() {
		List<String> list = Arrays.asList("Ram", "Shyam", "Jay", "Jagdish", "Jangdhiswaran");

		Optional<String> str=list.stream().max(Comparator.comparingInt(String::length));
		System.out.println(str);
	}

	private static void findFirst() {
		List<String> strList = Arrays.asList("Uday", "Ram", "Shyam");

		Optional<String> findFirst = strList.stream().findFirst();
		System.out.println(findFirst);

		Optional<String> findFirst2 = strList.stream().skip(2).findFirst();
		System.out.println(findFirst2);

	}

	private static void sortArray() {
		int[] array = { 2, 7, 5, 6, 2, 7, 8, 5 };

		int[] list = Arrays.stream(array).sorted().toArray();

		System.out.println(Arrays.toString(list));
	}

}
