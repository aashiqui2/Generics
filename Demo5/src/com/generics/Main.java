package com.generics;

import com.utility.Box;
import com.utility.Calculator;
import com.utility.Employee;
import com.utility.Pair;
import com.utility.Printer;
import com.utility.Utils;

public class Main {
	public static void main(String[] args) {
		Box<String> stringBox = new Box<>();
        stringBox.set("Java");
        System.out.println(stringBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println(intBox.get());
        
        
        Pair<Integer, String> pair = new Pair<>(1, "Apple");
        System.out.println(pair.getKey());
        System.out.println(pair.getValue());
        
        // Generic Method Call
        Printer.print("Hello");
        Printer.print(123);
        Printer.print(45.67);
        
        Integer[] nums = {1, 2, 3};
        String[] names = {"A", "B"};

        System.out.println(Utils.getFirst(nums));
        System.out.println(Utils.getFirst(names));
        
        // Bounded Generic
        Calculator<Integer> c1 = new Calculator<>();
        Calculator<Double> c2 = new Calculator<>();
        System.out.println(c1.square(2));
        System.out.println(c2.square(2.5));
        // Calculator<String> ❌ NOT allowed
        
        
        System.out.println(Calculator.max(10, 20));
        System.out.println(Calculator.max(2.5, 3.7));
        System.out.println(Calculator.max('A', 'B'));
        System.out.println(Calculator.max("apple", "banana"));
        
        // Custom class Comparator
        Employee e1 = new Employee(50000);
        Employee e2 = new Employee(60000);

        Employee maxEmp = Calculator.max(e1, e2);
        System.out.println(maxEmp);



	}
}
