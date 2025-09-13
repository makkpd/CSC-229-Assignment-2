package com.mycompany.csc229_211review_lab02hw;

/**
 * DriverClass is the entry point of the program.
 * It demonstrates creating a Student object,
 * setting its GPA via user input, and printing its details.
 * 
 * @author 
 */
import java.util.Scanner;

public class DriverClass {
	
	public static void main(String[] args) {
		// ToDo 5: Fix the error (Student constructor takes String, short not int)
		// ToDo 6: Fix the constructor of Student class (done below)
		// ToDo 7: Add a toString method for Student class (done below)
		
		Student std1 = new Student("James", (short)20);
		
		// ToDo 8: Set the gpa of the student using the scanner and user input and then print the output.
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter GPA for the student: ");
		double gpa = sc.nextDouble();
		std1.setGpa(gpa);
		
		// Print the student info
		System.out.println(std1);
		
		// ToDo 9: add comments and explain your code
		// The program creates a Student object, asks the user for their GPA,
		// assigns it to the object, and then prints the student's details.
		
		// ToDo 10: submit using a pull request.
	}

}
