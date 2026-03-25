package com.linkcode.encapsulation;

public class Customer {
	//private getter setters
	
	private int accno;
	String name;
	long mobile;
	String add;
	private String pass;
	
	private double bankbalance;
	
	public String getPass() {
		return this.pass;
	}

public double getBankBalance() {
	return this.bankbalance;
}
public void setBankBalance(double amount) {
	this.bankbalance+=amount;
}
public int getAccNo() {
	return this.accno;
}
public void setAccNo(int no) {
	this.accno=no;
}
public Customer(int accno, String name, long mobile, String add, double bankbalance,String pass) {
	
	this.accno = accno;
	this.name = name;
	this.mobile = mobile;
	this.add = add;
	this.bankbalance = bankbalance;
	this.pass=pass;
}
public void displayInfo() {
	System.out.println("Name"+name);
	System.out.println("AccNo"+accno);
	System.out.println("BankBalance"+bankbalance);
}


public void withdraw(double amount) {
	System.out.println("Widthrowing amount--------");
	this.bankbalance-=amount;
	System.out.println("Available Balance:"+this.bankbalance);
	
}

public void deposit(double amount) {
	bankbalance+=amount;
	
}
}