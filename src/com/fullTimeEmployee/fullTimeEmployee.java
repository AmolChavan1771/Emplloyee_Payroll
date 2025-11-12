package com.fullTimeEmployee;
import com.employee.Employee;
public class fullTimeEmployee extends Employee{
	private double monthlySalary;
	
	public fullTimeEmployee(String name, int id, double monthlySalary) {
		super(name,id);
		this.monthlySalary=monthlySalary;
	}
	
	public double countSalary() {
		return monthlySalary;
	}
}
