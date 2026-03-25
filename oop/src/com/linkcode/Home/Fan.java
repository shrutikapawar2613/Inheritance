package com.linkcode.Home;

public class Fan {
	
	
	public Fan(String cname, String color,  double power, double price) {
		
		this.cname = cname;
		this.color = color;
		this.power = power;
		this.price = price;
	}
	String cname;
	String color;
	double power;
	double price;
	
	void displayInfo() {
		System.out.println("company Name:"+cname);
		System.out.println("color:"+color);
		System.out.println("power:"+power);
		System.out.println("Price"+price);
	}
	public static void read() {
		System.out.println("On");
	}
	

}
