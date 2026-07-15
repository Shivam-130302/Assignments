/**
 * 
 */
package forloop.com.assignment_part3;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a Java program to print the squares of numbers from 1 to n.
 */
public class Square_of_1toN {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter the value");
		n = sc.nextInt();
		for( int i = 1; i<=n; i++) {
			System.out.print(" "+i*i+" ");
			
		}
		sc.close();
	}

}
