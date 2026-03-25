package com.linkcode.Home;

import java.util.Scanner;

public class fanMain {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Fan details");
		System.out.println("how many fan detail:");
		
		int n=sc.nextInt();
		
		Fan arr[]=new Fan[n];
		for(int i=0; i<n;i++) {
			System.out.println("Enter Fan Details:");
			System.out.println("Enter company Name:");
			String cname=sc.next();
			System.out.println("Enter Fan color:");
			String color=sc.next();
			System.out.println("Enter Fan Power:");
			double power=sc.nextDouble();
			System.out.println("Enter Fan Price:");
			double price=sc.nextDouble();
			
			arr[i]=new Fan(cname,color,power,price);
			
		}
		for(Fan a:arr) {
			System.out.println("------------------------------");
			System.out.println("Fan details added successfully");
			System.out.println("Fan cname:"+a.cname);
			System.out.println("fan color:"+a.color);
			System.out.println("fan Power:"+a.power);
			System.out.println("fan price:"+a.price);
			
			System.out.println("");
		}
		
	}

}
