/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name:-Write a program to calculate average of three integer nos. 
 */
public class Average_Of_Three_No {
	public static void main(String[] args) {
		int m1 , m2 , m3 , sum, avg;
		final int total_no = 3;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the m1 ");
		m1 = sc.nextInt();
		
		System.out.println("Enter the m2 ");
		m2 = sc.nextInt();
		
		System.out.println("Enter the m3 ");
		m3 = sc.nextInt();
		
		sum = m1+m2+m3;
		
		avg = sum/total_no ;
		
		System.out.println("The Average is :-  "+avg);
		sc.close();
		
	}

}
