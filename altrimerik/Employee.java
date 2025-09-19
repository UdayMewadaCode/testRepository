package com.test.altrimerik;

public class Employee {
	private int id;
	private String name;
	private double salery;

	
	
	public Employee(int id, String name, double salery) {
		super();
		this.id = id;
		this.name = name;
		this.salery = salery;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalery() {
		return salery;
	}

	public void setSalery(double salery) {
		this.salery = salery;
	}

}
