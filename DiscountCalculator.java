package com.codegnan.fundementals;

import java.util.Scanner;

public class DiscountCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the purchased amount: ");
		double purchaseAmount=sc.nextDouble();
		double discount=(purchaseAmount>=100)?0.2:(purchaseAmount>=50)?0.1:0.0;
		double discountAmount=purchaseAmount*discount;
		double remainingAmount=purchaseAmount-discountAmount;
		double percentDiscount=discount*100;
		System.out.println("amount after applying "+percentDiscount+" % discount: "+remainingAmount);
		System.out.println("discount applied :"+discountAmount);
		sc.close();
	}

}