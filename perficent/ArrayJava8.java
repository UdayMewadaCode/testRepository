package com.test.perficent;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayJava8 {
	public static void main(String[] args) {
		duplicateFromArray();
	}

	private static void duplicateFromArray() {
		int[] array = { 1, 2, 3, 4, 5, 1, 2, 5 };
		HashSet<Integer>seen= new HashSet<>();

		List<Integer> distinct = Arrays.stream(array).boxed().filter(n-> !seen.add(n)).collect(Collectors.toList());

		distinct.forEach(System.out::println);
	}
}
