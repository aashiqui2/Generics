package com.generics;

import com.generics.entity.Book;
import com.generics.entity.Laptop;
import com.generics.record.CommonRecord;


public class Demo {
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		Book book1 = new Book(1, "Java Basics");
		Book book2 = new Book(2, "Java Advanced");
		Laptop laptop1 = new Laptop(100, "HP");
		Laptop laptop2 = new Laptop(200, "Dell");
		
		CommonRecord<Book> bookRecord = new CommonRecord<Book>();
		bookRecord.addItem(book1);
		bookRecord.addItem(book2);

		Book book = bookRecord.getItem(0);
		System.out.println(book);

		CommonRecord<Laptop> laptopRecord = new CommonRecord<Laptop>();
		laptopRecord.addItem(laptop1);
		laptopRecord.addItem(laptop2);


		Laptop laptop = laptopRecord.getItem(0);
		System.out.println(laptop);
		
		CommonRecord<Object> objectRecord = new CommonRecord<Object>();
		objectRecord.addItem(book1);
		objectRecord.addItem(laptop2);
		objectRecord.addItem("Java");
		objectRecord.addItem(101);
		
		Laptop o = (Laptop) objectRecord.getItem(1);
		System.out.println(o);
		
		Object laptop3 = new Laptop(300, "Apple");
		System.out.println(laptop3);
		
		//CommonRecord<Object> objectRecord2 = new CommonRecord<Laptop>(); // Not allowed
		//objectRecord2.addItem(new Laptop(300, "Apple")); // OK
		//objectRecord2.addItem("Hello");  / Also OK, because it's Object
		
		CommonRecord<Laptop> laptopRecord2 = new CommonRecord<>();  // since java 7  best practice
		laptopRecord2.addItem(laptop1);
		laptopRecord2.addItem(laptop2);
		
		// CommonRecord<> laptopRecord3 = new CommonRecord<>(); // Not allowed
		// CommonRecord<> laptopRecord3 = new CommonRecord<Laptop>(); // Not allowed
		
		//raw type
		@SuppressWarnings("rawtypes")
		CommonRecord commonRecord = new CommonRecord(); // Backward compatibility 
		commonRecord.addItem(book1);
		commonRecord.addItem(laptop2);
		commonRecord.addItem("Java");
	}
}