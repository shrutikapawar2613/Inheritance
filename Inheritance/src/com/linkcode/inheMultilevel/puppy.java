package com.linkcode.inheMultilevel;

public class puppy extends Dog{
	public void play() {
		System.out.println("Play");
	}
	public static void main(String[] args) {
		puppy puppy=new puppy();
		puppy.play();
		puppy.bark();
		puppy.sleep();
	}
}
