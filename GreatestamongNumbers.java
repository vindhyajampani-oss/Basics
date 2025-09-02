package com.codegnan.fundementals;
import java.util.Scanner;
public class GreatestamongNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter First number:");
		int a=scanner.nextInt();
		System.out.println("Enter Second number:");
		int b=scanner.nextInt();
		String result=(a>b)?"a is Greater than b":"b is greater than a";
		System.out.println(result);
		scanner.close();
	}

}
