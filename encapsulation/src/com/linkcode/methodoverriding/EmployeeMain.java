package com.linkcode.methodoverriding;

public class EmployeeMain {
	
	public static void main(String[] args) {
		Employee emp=new Employee(1,"suraj",4000,"jm road pune");
		Employee obj=emp;
		//System.out.println(obj.toString());
		System.out.println(emp);
		//System.out.println(emp.toString());
		Employee emp1=new Employee(2,"suraj",4500,"fc road pune");
		System.out.println(emp1.toString());
		
		System.out.println(emp.equals(emp1));
		
	}
}
