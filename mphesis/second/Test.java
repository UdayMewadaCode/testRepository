package com.test.mphesis.second;

public class Test {

	public static void main(String[] args) {
		WaterMgmt wm = new WaterMgmt();

		Thread t1 = new Thread(wm);
		Thread t2 = new Thread(wm);

		t1.start();

		t1.run();

		/*
		 * t2.start();
		 * 
		 * t2.run();
		 */

		
	}

}
