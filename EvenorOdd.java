package com.codegnan.fundementals;
import java.util.Scanner;
public class EvenorOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number:");
		int number=scanner.nextInt();
		String result=number%2==0?"even":"odd";
		System.out.println(result);
		scanner.close();
		

	}

}
