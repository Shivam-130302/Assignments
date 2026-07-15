/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan Date:- 21/09/2025 Time:- 18:45:21 Project Name:-Write
 * a program to print the multiplication table of a given number.
 */
public class Table_of_N_number {
	public static void main(String[] args) {
		int i, n;
		System.out.println("Enter the Number");
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		System.out.println("Multiplication Table of " + n + ":");
		for (i = 1; i <= 10; i++) {
			System.out.println(n * i);
			sc.close();

		}

	}
	

}
