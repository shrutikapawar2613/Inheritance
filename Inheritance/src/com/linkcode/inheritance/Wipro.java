package com.linkcode.inheritance;

public class Wipro extends Company {
	String founder;
	int noofEmps;
	String department;
	
	public void develop() {
		System.out.println("Working on projects");
	}
	
	public void display() {
		System.out.println("CTYPE:"+this.ctype);
		System.out.println("Founder:"+this.founder);
		System.out.println("No of Employees:"+this.noofEmps);
		System.out.println("Turnover:"+this.turnover);
	}
	
	public static void main(String[] args) {
		
		Wipro wipro=new Wipro();
		wipro.noofEmps=1000;
		wipro.ctype="IT Company";
		wipro.founder="Premji";
		wipro.turnover=30000000;
		wipro.display();
		wipro.service();
		//wipro.develop();
		
		Company Company=new Company();
		Company.service();
	}
}
