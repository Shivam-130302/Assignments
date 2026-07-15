/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a program to accept a number and find it is even or odd.
 */
public class Find_Even_Ood {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter an no. :- ");
		n = sc.nextInt();
		if( n % 2 == 0) {
			System.out.println( n + " The number is even");
		}else {
			System.out.println(n+ " The number is odd");
		}
		
		sc.close();
	}
	

}
