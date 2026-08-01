package com.utility;

public class Employee implements Comparable<Employee> {
    int salary;

    public Employee(int salary) {
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee e) {
        return Integer.compare(this.salary, e.salary);
    }

	@Override
	public String toString() {
		return "Employee [salary=" + salary + "]";
	}
    
    
}

