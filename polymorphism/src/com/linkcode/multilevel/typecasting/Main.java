package com.linkcode.multilevel.typecasting;

public class Main {
	public static void main(String[] args) {
		//upcasting  
//		Wipro wipro=new Wipro();
//		wipro.project();
//		wipro.task();
//		wipro.work();
//		
//		IT it=wipro;
//		it.task();
//		it.work();
//		
//		Company company=it;
//		company.task();
//		
		
		//downcasting
		Company company=new Wipro();
		company.task();
		
		IT it=(IT)company;
		it.task();
		it.work();
		
		Wipro wipro=(Wipro)it;
		wipro.task();
		wipro.work();
		wipro.project();
		
	}

}
