package com.test.epam2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test02 {

	public static void main(String[] args) {
		List<Transaction> transactions = Arrays.asList(new Transaction("credit", 100), new Transaction("debit", 50));

		double sum = transactions.stream()
				.mapToDouble(t -> t.getType().equalsIgnoreCase("credit") ? t.getAmount() : -t.getAmount()).sum();
		
		System.out.println(sum);
	}

}
