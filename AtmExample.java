package com.codegnan.fundementals;
import java.util.Scanner;
public class AtmExample {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double accountbalance=50000;
		System.out.println("Enter withdrawl amount : ");
		double withdrawamount=sc.nextDouble();
		if (withdrawamount <= accountbalance) {
			System.out.println("withdrawn successfully : "+withdrawamount+"remaining account balance : "+accountbalance);
		}else {
			System.out.println("insufficient funds");
			
		}
		sc.close();
		
		

	}

}
