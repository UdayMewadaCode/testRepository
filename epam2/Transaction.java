package com.test.epam2;


public class Transaction {
	private String type;
	private int amount;

	public Transaction(String type, int amount) {
		this.type = type;
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public int getAmount() {
		return amount;
	}

	@Override
	public String toString() {
		return "Transaction{" + "type='" + type + '\'' + ", amount=" + amount + '}';
	}
}
