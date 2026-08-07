package com.test.epam3;

import java.util.Comparator;
import java.util.function.Predicate;

public class Test {

	public static void main(String[] args) {

		// input=aaAAAABBbbbCccc
		// output=aBC

		usingLoop();
		uisngStream();

	}

	private static void uisngStream() {
		String str = "aaAAAABBbbbCccc";
		
		
		
	}

	private static void usingLoop() {
		String str = "aaAAAABBbbbCccc";
		StringBuilder builder = new StringBuilder();
		char output = str.charAt(0);
		builder.append(str.charAt(0));
		for (int i = 0; i < str.length() - 1; i++) {

			if (!str.valueOf(str.charAt(i)).equalsIgnoreCase(str.valueOf(str.charAt(i + 1)))) {

				builder.append(str.charAt(i + 1));
			}

		}
		System.out.println(builder);

	}

}
