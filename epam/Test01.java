package com.test.epam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test01 {
	public static void main(String[] args) {
		// How do you find the color with the most ocuurences in java8?
		ArrayList<String> colors = new ArrayList<>(
				Arrays.asList("blue", "yellow", "green", "blue", "green", "yellow", "blue", "purple"));
		Map<String, Long> collect = colors.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		Optional<Entry<String, Long>> max = collect.entrySet().stream().max(Map.Entry.comparingByValue());
		
		System.out.println(max);
		
		
		

	}
}
