package com.linkcode.inheMultilevel2;

public class BMW extends Car{
	public void fuelType() {
		System.out.println("fuelType");		
	}
	public static void main(String[] args) {
		BMW bmw=new BMW();
		bmw.model();
		bmw.brand();
		bmw.fuelType();
	}
}
