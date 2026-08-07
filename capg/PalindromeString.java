package com.test.capg;

import java.util.Arrays;

public class PalindromeString {

	public static void main(String[] args) {
		String str="abc";
		String str1="cbawer";
		String rstr=str.replace("\\s", "");
		String rstr1=str1.replace("\\s", "");
		
		char [] strarray=rstr.toCharArray();
		char [] strarray1=rstr.toCharArray();
		
		Arrays.sort(strarray);
		Arrays.sort(strarray1);
		
		if(strarray.length==strarray1.length) {
			if (Arrays.equals(strarray, strarray1)) {
				System.out.println("string is anagram");
			}
			
		}
		
		
	}
	

}
