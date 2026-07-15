/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:. Write a Java program to calculate the square root of a number. 
 */
public class Square_Root_Of_No {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n , sqr;
		System.out.println("Enter the number");
		n = sc.nextInt();
		if(n<0) {
		System.out.println("The nagetive no.Don't have Square root");
		}else {
			sqr = n*n;
			System.out.println("the square root of no. is :- "+sqr);
		}
		sc.close();
		
	}

}
