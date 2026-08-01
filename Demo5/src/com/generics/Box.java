package com.generics;

public class Box {
	 Object value;
	 
	 public static void main(String[] args) {
		 Box box = new Box();
		 //box.value=1;
		 //box.value=3.17;
		 box.value = "Hello";

		 //Integer x = (Integer) box.value; 
		 //Double x= (Double) box.value;
		 String x=(String) box.value;
		 
		 System.out.println(x);
	}
}
/*
 * No type safety
 * Requires casting
 * Errors happen at runtime
*/
