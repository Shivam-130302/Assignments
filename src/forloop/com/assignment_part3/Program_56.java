/**
 * 
 */
package forloop.com.assignment_part3;

import java.util.Scanner;

/**
 * Author:-shubham mahajan Date:- 23/09/2025 Time:- 17:51:21 Project Name:-Write
 * a Java program to accept 10 numbers and find the largest and smallest among
 * them.
 */
public class Program_56 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter " + 10 + " numbers:");
		int num = sc.nextInt();
		int largest = num;
		int smallest = num;

		for (int i = 1; i < 10; i++) {
			num = sc.nextInt();

			if (num > largest) {
				largest = num;
			}
			if (num < smallest) {
				smallest = num;
			}
		}

		System.out.println("Largest number: " + largest);
		System.out.println("Smallest number: " + smallest);
		sc.close();
	}
}
