package com.test.photon;

import java.util.Iterator;

public class Test01 {
	public static void main(String[] args) {
		String str = "leet**cod*e";
		//output="lecoe"
		StringBuffer buffer = new StringBuffer();
		// char[] ch = str.toCharArray();

		for (char ch : str.toCharArray()) {
			if (ch == '*') {
				buffer.deleteCharAt(buffer.length()-1);
			}
			else {
				buffer.append(ch);
			}
			
		}

		System.out.println(buffer);

	}
}
