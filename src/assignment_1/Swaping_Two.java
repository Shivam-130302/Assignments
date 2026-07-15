/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 18:55:21
   Project Name:-Write a Java program to swap two numbers without using a third variable.
 */
public class Swaping_Two {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a , b ;
		System.out.println("Enter the value of A");
		a = sc.nextInt();
		
		System.out.println("Enter the value of B");
		b = sc.nextInt();
		
		System.out.println("Before Swaping A value = "+a+"  B value = "+b);
		a= a+b;
		b= a-b;
		a= a-b;
		
		System.out.println("After Swaping A vale = "+a+"  B value = "+b);
		
		sc.close();
		
	}

}
