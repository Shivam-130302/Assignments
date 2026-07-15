/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 19:10:21
   Project Name:- Write a Java program to swap two numbers using a third variable. 
 */
public class Swap_Two_No {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a ,b , temp;
		System.out.println("Enter an A value");
		a = sc.nextInt();
				
		System.out.println("Enter an B value");
		b = sc.nextInt();
		
		System.out.println("Before Swaping A value = "+a+  "  B value = "+b);
		
		temp = a;
		a = b;
		b = temp;
		
		System.out.println("After Swaping  A value = "+a+"  B value ="+b);
		
		sc.close();
		
	}
	

}
