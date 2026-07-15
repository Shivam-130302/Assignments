/**
 * 
 */
package forloop.com.assignment_part3;

import java.util.Scanner;

/**
 * Author:-shubham mahajan Date:- 23/09/2025 Time:- 17:51:21 Project Name:-
 * Write a Java program to accept 10 numbers and count how many are positive,
 * negative, or zero.
 */
public class Program_55 {
	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        int positive = 0, negative = 0, zero = 0;

	        System.out.println("Enter 10 numbers:");

	        for (int i = 1; i <= 10; i++) {
	            int num = sc.nextInt();

	            if (num > 0) {
	                positive++;
	            } else if (num < 0) {
	                negative++;
	            } else {
	                zero++;
	            }
	        }

	        System.out.println("Positive numbers: " + positive);
	        System.out.println("Negative numbers: " + negative);
	        System.out.println("Zero numbers: " + zero);
	sc.close(); 
	}
	
	}