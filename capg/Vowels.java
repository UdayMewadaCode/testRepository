package com.test.capg;

public class Vowels {

	public static void main(String[] args) {
		
		
		String str="uday";
		System.out.println(checkVowels(str));
		
		

	}

	private static boolean checkVowels(String str) {
		if(str.toLowerCase().matches(".*[aeiou].*")) {
			return true;
		}
		return false;
		
	}

}
