package com.linkcode.derivedTypecasting;

public class Main {
	public static void main(String[] args) {
		//upcasting -child-->parent
//		Puppy puppy=new Puppy();
//		puppy.play();
//		puppy.bark();
//		puppy.sleep();
//		
//		Dog dog=puppy;//upcasting
//		dog.bark();
//		dog.sleep();
//		//dog.play();
//		
//		Animal animal=dog;
//		animal.sleep();
//		//animal.bark();
//		//animal.play();
		
		
		//downcasting parent-->child
		//cast -class name
		
		Animal animal=new Puppy();
		animal.sleep();
		Dog dog=(Dog)animal; //downcasting
		dog.bark();
		dog.sleep();
		
		Puppy puppy=(Puppy)dog;
		puppy.bark();
		puppy.play();
		puppy.sleep();
		
	}
		
}
