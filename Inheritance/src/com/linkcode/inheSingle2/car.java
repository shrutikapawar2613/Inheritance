package com.linkcode.inheSingle2;

public class car extends vehicle{
	public void drive() {
		System.out.println("drive");
	}
	public static void main(String[] args) {
		car Car=new car();
		Car.company();
		Car.drive();
	}
}
