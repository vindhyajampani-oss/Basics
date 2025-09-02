package com.codegnan.fundementals;
import java.util.Scanner;
public class Division {

	public static void main(String[] args) {
	            Scanner scanner=new Scanner(System.in);
				System.out.println("Enter a number:");
				int number=scanner.nextInt();
				String result=((number%5==0)&&(number%3==0))?"Number is divisible by both 3 and 5":"Number is not divisible both by 3 and 5";
				System.out.println(result);
				scanner.close();

			}

		}
	


