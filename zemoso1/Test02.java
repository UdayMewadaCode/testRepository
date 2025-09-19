package com.test.zemoso1;

import java.util.Arrays;

public class Test02 {

	public static void main(String[] args) {
		int[] array = { 100, 4, 200, 1, 3, 2 };

		Arrays.sort(array);
		int count = 1;
		int temp = 0;

		for (int i = 0; i < array.length - 1; i++) {
			if (array[i + 1] - array[i] == 1) {
				count++;
			}
			
		
		}

		System.out.println(count);

	}

}
