package com.linkcode.inheSingle;

public class dog extends animal{
	public void bark() {
		System.out.println("bark");
	}
	public static void main(String[] args) {
		dog Dog=new dog();
		Dog.bark();
		Dog.eat();
	}
}
