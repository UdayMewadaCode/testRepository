package com.test.epam;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Test02 {
	public static void main(String[] args) {
		// Input: nums = [8, 7, 2, 5, 3, 1]target = 10
		// Output: Pair found (8, 2)orPair found (7, 3)*/

		int[] array = { 8, 7, 2, 5, 3, 1 };
		int target = 10;

		forLoop(array, target);

		usingStream();
	}

	private static void usingStream() {

		int target = 10;
		List<Integer> list = Arrays.asList(8, 7, 2, 5, 3, 1);

		Set<Integer> seen = new HashSet<>();
		

	}

	private static void forLoop(int[] array, int target) {
		for (int i = 0; i < array.length; i++) {

			for (int j = i + 1; j < array.length; j++) {
				if (array[i] + array[j] == target) {
					System.out.println(array[i] + " : " + array[j]);
				}

			}

		}
	}
}
