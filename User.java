package com.codegnan.fundementals;
import java.util.Scanner;
public class User {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter your character: ");
		char value= scanner.next().charAt(0);
		int ascii= (int) value;
		System.out.println("ascii value is : "+value +ascii);
		scanner.close();
		

	}

}
