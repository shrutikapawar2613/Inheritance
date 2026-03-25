package com.linkcode.inheSingle3;

public class student extends person{
	public void study() {
		System.out.println("study");
	}
	public static void main(String[] args) {
		student Student=new student();
		Student.study();
		Student.walk();
	}
}
