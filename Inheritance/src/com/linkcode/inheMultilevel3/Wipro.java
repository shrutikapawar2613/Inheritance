package com.linkcode.inheMultilevel3;

public class Wipro extends IT{
	public void project() {
		System.out.println("project");
	}
	public static void main(String[] args) {
		Wipro wipro=new Wipro();
		wipro.work();
		wipro.develop();
		wipro.project();
	}
}
