/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
 *  Date:- 23/09/2025 
 * Time:- 17:51:21
 *  Project Name:-Write a Java program to find the sum of all odd digits from a given number.
 */
public class Sum_Of_Odd_no {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		int sum = 0;
		System.out.println("Enter the value till where you want to add the odd no. :-");
		n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			if (i % 2 != 0) {
				sum += i;
			}
		}
		System.out.println("Sum of even numbers from 1 to " + n + " is: " + sum);
		sc.close();
	}

}
