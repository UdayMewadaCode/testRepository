package com.test.capg2;

import java.util.HashMap;
import java.util.Map;

public class Test {

	public static void main(String[] args) {
		// string check reapeating char
		// print repeating char
		System.out.println(charAccurance());

	}

	private static boolean charAccurance() {
		String str = "aaabc";
		boolean  flag = false;
		Map<Character, Integer> map = new HashMap<>();

		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		/*
		 * map.forEach((key, value) -> { if (value >1) {
		 * 
		 * 
		 * System.out.println(key); flag = true; }
		 * 
		 * });
		 */
		
		
		return flag;
	}

}
