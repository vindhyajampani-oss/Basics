package com.codegnan.fundementals;
import java.util.Scanner;
public class LeapyearorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a year");
		int year=scanner.nextInt();
		//String result=(year%4==0)&&(year%100!=0||year%400==0)?"It is a leap year":"It is not a leap year";
		String result=year%4==0?"It is a leap year":"It is not a leap year";
		System.out.println(result);
		scanner.close();
	}

}
