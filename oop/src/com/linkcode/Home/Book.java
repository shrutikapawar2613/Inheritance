package com.linkcode.Home;

public class Book {
	
	String bookName;
	String author;
	int noOfPages;
	double price;
	public Book(String bookName, String author, int noOfPages, double price) {
		
		this.bookName = bookName;
		this.author = author;
		this.noOfPages = noOfPages;
		this.price = price;
	}
	
	void displayInfo() {
		System.out.println("Book Name:"+bookName);
		System.out.println("Author:"+author);
		System.out.println("Price"+price);
	}
	public static void read() {
		System.out.println("reading");
	}
	
	
}
