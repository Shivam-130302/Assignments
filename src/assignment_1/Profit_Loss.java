/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan Date:- 21/09/2025 Time:- 17:45:15 Project Name:-Write
 * a program to accept selling price and cost price and find the profit or loss.
 */
public class Profit_Loss {
	public static void main(String[] args) {
		double SP, CP;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Selling Price");
		SP = sc.nextInt();

		System.out.println("Enter the Cost Price");
		CP = sc.nextInt();

		if (SP > CP) {
			System.out.println("Profit");
		} else if (CP == SP) {
			System.out.println("Both are Equal");
		} else {
			System.out.println("Loss");
		}

		sc.close();

	}

}
