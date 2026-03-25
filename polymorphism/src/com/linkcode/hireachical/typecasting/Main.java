package com.linkcode.hireachical.typecasting;

public class Main {
	public static void main(String[] args) {
		//upcasting
//		Dog dog=new Dog();
//		dog.sleep();
//		dog.eat();
//		
//		Cat cat=new Cat();
//		cat.eat();
//		cat.play();
//		
//		Animal animal=dog;
//		animal.eat();
//		
//		animal=cat;
//		animal.eat();
		
		//downcasting
		Animal animal=new Dog();
		animal.eat();
		
		Dog dog=(Dog)animal;
		dog.eat();
		dog.sleep();
		
		Cat cat=(Cat)animal;
		cat.eat();
		cat.play();
		
	}
}
