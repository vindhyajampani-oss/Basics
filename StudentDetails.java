package com.codegnan.fundementals;
import java.util.Scanner;
public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Name:");
		String name=scanner.next();
		System.out.println("Enter Roll Number:");
		int rollnumber=scanner.nextInt();
		System.out.println("Enter Age:");
		int age=scanner.nextInt();
		System.out.println("Enter Grade");
		String grade=scanner.next();
		System.out.println("\n---Student Details---");
		System.out.println("Name:"+name);
		System.out.println("\n---Roll Number---");
		System.out.println("Roll Number:"+rollnumber);
		System.out.println("\n---Age---");
		System.out.println("Age:"+age);
		System.out.println("\n---Grade---");
		System.out.println("Grade:"+grade);
		scanner.close();
	}

}
