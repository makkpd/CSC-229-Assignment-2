package com.mycompany.csc229_211review_lab02hw;

/**
 * Student class extends Person and represents a student entity.
 * It includes an additional field GPA, along with getter, setter, and toString.
 * 
 * @author 
 */
public class Student extends Person {
	// ToDo 1: Make this class a child of Person (done)
	
	// ToDo 3: Add a field for GPA and create setter and getter (done)
	private double gpa;
	private String address;
	
	// ToDo 2: Fix the resulting errors (constructor must match Person)
	public Student(String name, short age) {
		super(name, age);
		this.address = "Unknown"; // default address
	}
	
	// Getter and setter for GPA
	public double getGpa() {
		return gpa;
	}
	
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	
	// Implement abstract methods from Person
	@Override
	public String getAddress() {
		return address;
	}
	
	@Override
	public void setAddress(String address) {
		this.address = address;
	}
	
	// ToDo 7: Add a toString method for Student class (done)
	@Override
	public String toString() {
		return "Student [Name=" + getName() + 
		       ", Age=" + getAge() + 
		       ", Address=" + address + 
		       ", GPA=" + gpa + "]";
	}
	
	// ToDo 4: Add comments to your code (done above for each method)
}
