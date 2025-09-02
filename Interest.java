package com.codegnan.fundementals;
import java.util.Scanner;
public class Interest {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Principal Amount:");
		double principal=scanner.nextDouble();
		System.out.println("Enter Annual Rate of intrest (in%):");
		double rate=scanner.nextDouble();
		System.out.println("Enter time (in months):");
		int time=scanner.nextInt();
		double timeinyears=time/12.0;
		double simpleIntrest=(principal*timeinyears*rate)/100;
		double compoundIntrest=principal*Math.pow((1+rate/100), time)-principal;
		System.out.println("\n---Interst Calculation---");
		System.out.println("Simple Intrest:"+simpleIntrest);
		System.out.println("Compound Intrest:"+compoundIntrest);
		scanner.close();
	}

}
