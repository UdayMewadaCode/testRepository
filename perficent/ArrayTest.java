package com.test.perficent;

import java.util.HashSet;

public class ArrayTest {

	public static void main(String[] args) {
		duplicateArray();

	}

	private static void duplicateArray() {
		int[] array = { 1, 2, 3, 4, 5, 1, 2, 5 };
		

		HashSet<Integer> set = new HashSet<>();
		HashSet<Integer> duplicateSet = new HashSet<>();

		for (int num : array) {
			if (!set.add(num)) {
				duplicateSet.add(num);
			}
		}

		System.out.println(set);
		System.out.println(duplicateSet);
	}
}
