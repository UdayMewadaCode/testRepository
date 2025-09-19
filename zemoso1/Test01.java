package com.test.zemoso1;

import java.util.Iterator;

public class Test01 {

	public static void main(String[] args) {

		// Output: [1, 3, 12, 0, 0]

		int[] array = { 0, 1, 0, 3, 12 };
		int count = 0;
		

		for (int i = 0; i < array.length; i++) {
			if (array[i] != 0) {
				array[count] = array[i];
				count++;

			}

		}

		for (int i = count; i < array.length; i++) {
			array[i] = 0;
		}

		for (int n : array) {
			System.out.println(n);
		}

	}

}
