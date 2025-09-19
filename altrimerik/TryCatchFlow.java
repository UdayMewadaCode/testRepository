package com.test.altrimerik;

public class TryCatchFlow {

	public static void main(String[] args) {
		try {
			System.out.println("from try");
			int res=10/0;
			System.out.println(res);
		} catch (Exception e) {
			System.out.println("main exaception");
		} finally {
			System.out.println("from final");
		}
	}

}
