package com.codegnan.fundementals;
import java.util.Scanner;
public class PassorFail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("Enter your marks: ");
           int marks =sc.nextInt();
           String result = marks>=35?"Pass":"Fail";
           System.out.println(result);
   		       sc.close();
	}

}
