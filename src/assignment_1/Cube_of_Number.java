/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 19:05:21
   Project Name:- Write a Java program to print the cube of a given number. 
 */
public class Cube_of_Number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an value");
		int n , c;
		n = sc.nextInt();
		c = n*n*n;
		System.out.println("The Cube of Number is :-"+c);
		
		sc.close();
	}

}
