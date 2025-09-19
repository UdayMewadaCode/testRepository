package com.test.mphesis.second;

public  class  WaterMgmt implements Runnable {
	@Override
	public void  run() {
		int atome = 0;
		int hydroAtom = 0;
		int oxiAtom = 0;

		for (int i = 0; i < 500; i++) {
			if (i % 2 == 0) {
				hydroAtom++;
			} else {
				oxiAtom++;
			}
		}

		atome = hydroAtom + oxiAtom;

		System.out.println("molicule :" + atome);

	}
}
