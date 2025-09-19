package com.test.capg;

public class PrimeCheck {

	public static void main(String[] args) {
		int number=19;
		
		for(int n=2;n<=number/2;n++) {
			if(n%2==0) {
				System.out.println("number is not  prime");
			}
			else
			{
				System.out.println("number is   prime");	
			}
		}
		
	}

}
