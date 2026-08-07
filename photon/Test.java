package com.test.photon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class Test {

	public static void main(String[] args) {
		// input: {"greeks", "greaks", "greakes"}
		// output: gre

		List<String> stringList = new ArrayList<>();

		String[] strings = { "greeks", "greaks", "greakes","greats" };

		for (String str : strings) {
			stringList.add(str);
		}

		Stream<String> map = stringList.stream().filter(str -> str.contains("gre"))
				.map(string -> string.substring(0, 3));

		map.forEach(System.out::println);

	}

}
