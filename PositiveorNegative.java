package com.codegnan.fundementals;
import java.util.Scanner;
public class PositiveorNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number:");
		int number=scanner.nextInt();
		String result=number>=0?"It is a Positive Number":"It is a Negitive Number";
		System.out.println(result);
		scanner.close();
	}

}
