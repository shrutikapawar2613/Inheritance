package com.linkcode.inhrHierachical;

public class bike extends vehicle{
	public void brand() {
		System.out.println("brand");
	}
	public static void main(String[] args) {
		bike Bike=new bike();
		Bike.brand();
		Bike.speed();
		car Car=new car();
		Car.color();
	}
}
