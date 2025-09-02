package com.codegnan.fundementals;
import java.util.Scanner;
public class GradesofStudent {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks:");
		int marks=sc.nextInt();
		String finalgrade=(marks>=90)?"o":(marks>=80)?"s":(marks>=70)?"a":(marks>=60)?"b":(marks>=50)?"c":(marks>=40)?"d":"f";
		System.out.println("Student marks:"+marks+"\nGrade is:"+finalgrade);
		sc.close();
		
		
		

	}

}
