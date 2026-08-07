package com.test.capg;

public class Swap {

	public static void main(String[] args) {
		int a=1;
		int b=20;
		
          System.out.println("b:"+b);
		  System.out.println("a:"+a);
		
		b=a+b;
		a=b-a;
		b=b-a;
		System.out.println("b:"+b);
		System.out.println("a:"+a);
		

	}

}
