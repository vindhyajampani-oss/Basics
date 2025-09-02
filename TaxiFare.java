package com.codegnan.fundementals;
import java.util.Scanner;
public class TaxiFare {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the distance travelled: ");
		double distance=sc.nextDouble();
		
		double fare=(distance<=2)?50:(distance<=10)?50+(distance-2)*15:(distance<=20)?50+8*15+(distance-10)*10:0;
		fare = (distance > 20)? 0.95 * (50 + 8 *15 + 10 * 10 + (distance - 20) * 10): fare;
		System.out.println("Total fare: "+fare);
		sc.close();
		
				
		

	}

}
