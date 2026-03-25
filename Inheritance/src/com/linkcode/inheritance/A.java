package com.linkcode.inheritance;

public class A extends B{
	
	static int a;
	
	public static void test() {
		System.out.println("Test method od a");
	}
	static {
		System.out.println("Static block of a");
	}
	public static void main(String[] args) {
		test1();
		test();
		
		
	}
}

