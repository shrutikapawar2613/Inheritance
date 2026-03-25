package com.linkcode.Home;

import java.util.Scanner;

public class BookMain {
	
		static Scanner sc=new Scanner(System.in);
		static Book books[]=new Book[50];
		static int count;
		
		static {
		books[count++]=new Book("harry","jk rowling",100,300);
		books[count++]=new Book("artOf","jk rowling",100,300);
		books[count++]=new Book("harry","jk rowling",100,300);
	}
		
	public static void main(String[] args) {
		boolean flag=true;
		
		while(flag) {
			System.out.println("Book Management");
			System.out.println("1.Add Book");
			System.out.println("2.Find book by name");
			System.out.println("3.update book details");
			System.out.println("4.Display all books");
			System.out.println("5.Delete a book");
			System.out.println("6.exit");
			System.out.println("Enter your choice:");
			int ch=sc.nextInt();
			switch(ch) {
			case 1->addBook();
			case 2->findBookByName();
			case 3->updateBook();
			case 4->display();
			case 5->deleteBook();
			case 6->flag=false;
			default->System.out.println("Invalid choice");
			}
		}
	}

	private static void deleteBook() {
		System.out.println("Enter book name to delete:");
	    String name = sc.next();

	    boolean found = false;

	    for (int i=0;i<count;i++) {
	        if (books[i].bookName.equalsIgnoreCase(name)) {

	            for (int j= i;j<count- 1;j++) {
	                books[j]=books[j+1];
	            }

	            books[count-1]=null;
	            count--;

	            System.out.println("Book deleted successfully!");
	            found = true;
	            break;
	        }
	    }

	    if (!found) {
	        System.out.println("Book not found!");
	    }
		
	}

	private static void updateBook() {
		System.out.println("Enter book name:");
		String name=sc.next();
		boolean flag=false;
		for(int i=0;i<count;i++) {
			if(books[i].bookName.equalsIgnoreCase(name)) {
				System.out.println("Book found");
				System.out.println("Enter new author:");
	            sc.nextLine();
	            String author = sc.nextLine();

	            System.out.println("Enter new no of pages:");
	            int pages = sc.nextInt();

	            System.out.println("Enter new price:");
	            double price = sc.nextDouble();

	            books[i].author = author;
	            books[i].noOfPages = pages;
	            books[i].price = price;

	            System.out.println("Book updated successfully!");
	            flag = true;
	            break;
			}
			
		}
	}

	private static void findBookByName() {
		System.out.println("Enter book name:");
		String name=sc.next();
		boolean flag=true;
		for(int i=0;i<count;i++) {
			if(books[i].bookName.equalsIgnoreCase(name)) {
				System.out.println("Book found");
				flag=false;
				System.out.println("------------------------------");
				books[i].displayInfo();
				System.out.println("--------------------------------");
			}
		}
		if(flag) {
			System.out.println("Book not found");
		}
		
	}

	private static void display() {
		System.out.println("Book details");
		System.out.println("---------------------------");
		for(int b=0;b<count;b++) {
			books[b].displayInfo();
			System.out.println("-----------------------------");
		}
	}

	private static void addBook() {
		System.out.println("Enter Book name:");
		String name=sc.next();
		System.out.println("Enter Book author");
		sc.nextLine();
		String author=sc.nextLine();
		System.out.println("Enter no of pages:");
		int no=sc.nextInt();
		System.out.println("Enter Book price:");
		double price=sc.nextDouble();
		books[count++]=new Book(name,author,no,price);
		System.out.println("Book added successfully");
		}
}
