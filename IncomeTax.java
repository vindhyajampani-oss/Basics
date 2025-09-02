package com.codegnan.fundementals;
import java.util.Scanner;
public class IncomeTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the salary: ");
		double salary=sc.nextDouble();
		double tax=(salary<300000)?salary*0.05:(salary<=1000000)?salary*0.10:salary*0.15;
		tax=(salary>200000)?tax*0.99:salary;
		System.out.println("total tax for pay : "+tax);
		sc.close();
		

}
}
