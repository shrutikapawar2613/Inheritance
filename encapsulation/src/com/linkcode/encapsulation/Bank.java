package com.linkcode.encapsulation;

import java.util.Scanner;

public class Bank {
	static Scanner sc=new Scanner(System.in);
	static Customer cust1;
	
	public static void main(String[] args) {
		boolean flag=true;
		while(flag) {
			System.out.println("----Welcome to SBI---");
			System.out.println("1.Create new Account");
			System.out.println("2.Check Balance");
			System.out.println("3.Withdraw Money");
			System.out.println("4.Deposite Money");
			System.out.println("5.Exit");
			System.out.println("Enter your choice:");
			int ch=sc.nextInt();
			switch(ch) {
			case 1->{
				System.out.println("Enter your name:");
				String name=sc.next();
				System.out.println("Enter your mobile:");
				long mobile=sc.nextLong();
				System.out.println("Enter your Address");
				String add=sc.next();
				System.out.println("Enter acc no:");
				int acc=sc.nextInt();
				System.out.println("Enter Amount:");
				double amount=sc.nextDouble();
				System.out.println("Generating Account no:");
				int accno=((int)Math.random()*10000);
				System.out.println("Account No:"+accno);
				System.out.println("Enter password");
				String pass=sc.next();
				cust1=new Customer(accno,name,mobile,add,amount,pass);
				System.out.println("Account Created Succesfully");
			}
			case 2->{
				System.out.println("Available Balance:"+cust1.getBankBalance());
			}
			case 3->{
				System.out.println("Enter Account no:");
				int acc=sc.nextInt();
				System.out.println("Enter password:");
				String pass=sc.next();
				if(acc==cust1.getAccNo()&&pass.equals(cust1.getPass())) {
					System.out.println("Enter Amount to withdraw:");
					double amount=sc.nextDouble();
					if(cust1.getBankBalance()>amount) {
						cust1.withdraw(amount);
					}else {
						System.out.println("insufficient bank balance!");
					}
					
				}else {
					System.out.println("user not present or invalid pin");
				}
			}
			case 4->{
				System.out.println("Enter account no:");
				int acc=sc.nextInt();
				
				System.out.println("Enter password:");
				String pass=sc.next();
				
				if(acc==cust1.getAccNo()&&pass.equals(cust1.getPass())){
					System.out.println("Enter amount to diposite:");
					double amount=sc.nextDouble();
					
					cust1.deposit(amount);
					System.out.println("Amount Diposited Successfully");
				}else {
					System.out.println("Invalid Account or Password");
				}
			}
			case 5->{
				flag=false;
			}
			}
		}
	}

}
