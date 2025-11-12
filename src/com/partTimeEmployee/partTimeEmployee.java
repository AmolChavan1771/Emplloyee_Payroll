package com.partTimeEmployee;
import com.employee.Employee;

public class partTimeEmployee extends Employee {
	private int hourWorked;
	private int hourCharge;
	
	public partTimeEmployee(String name,int id,int hourWorked,int hourCharge ) {
		super(name,id);
		this.hourWorked=hourWorked;
		this.hourCharge=hourCharge;
	}
	
	public double countSalary() {
		return hourWorked * hourCharge;
	}
}
