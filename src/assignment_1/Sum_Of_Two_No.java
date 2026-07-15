/**
 * 
 */
package assignment_1;
import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name:-Write a program to find the sum of two integers.
 */
public class Sum_Of_Two_No {
	public static void main(String[] args) {
		int a , b , Sum;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the A value");
		a = sc.nextInt();
		
		System.out.println("Enter the B value");
		b = sc.nextInt();
		
		Sum = a+b;
		System.out.println("The Sum of A and B is :-"+Sum);
		sc.close();
		
	}
	

}
