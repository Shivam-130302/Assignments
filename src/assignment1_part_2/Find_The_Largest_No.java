/**
 * 
 */
package assignment1_part_2;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name:- Write a program to accept three number and find largest no
 */
public class Find_The_Largest_No {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		int a , b;
		System.out.println("Enter the A value :- ");
		a = sc.nextInt();
		System.out.println("Enter the B value :- ");
		b = sc.nextInt();
		if (a>b ) {
			System.out.println("A is largest no. :- "+a);
		}else
			System.out.println("B is largest no :-"+b);
		
		sc.close();
	}

}
