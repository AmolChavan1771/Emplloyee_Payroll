package com.employee;

public abstract class Employee {
	private String name; 
	private int id;     
	
	public Employee(String name, int id) {
		this.name=name;
		this.id=id;
	}   
	
	public Employee() {
		
	}
	
	public String getName() {
		return name;
	}	
	public int getId() {
		return id;
	}
	
	public abstract double countSalary();
	
	@Override
	public String toString() {
		return "Employee : Name - "+name+" id - "+id+" CountSalary - "+countSalary();
	}
}
