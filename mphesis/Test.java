package com.test.mphesis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {

	public static void main(String[] args) {
		Map<String, Integer> hasmap = new HashMap<>();
		List<String> list = new ArrayList<>();
		hasmap.put("Uday", 01);
		hasmap.put("Abhi", 02);
		hasmap.put("Nitin", 03);
		
		
		
		
		for (Map.Entry<String, Integer> entry : hasmap.entrySet()) {
			String key = entry.getKey();
			Integer val = entry.getValue();

			list.add(key);

		}

		List<String> list2 = list.stream().map(string -> string.toUpperCase()).toList();
		
		System.out.println(list2);

	}

}
