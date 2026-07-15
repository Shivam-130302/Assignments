/**
 * 
 */
package forloop.com.assignment_part3;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a Java program to print all numbers from n down to 1. 
 */
public class N_Down_To_1 {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		int n;
		System.out.println("Enter the any value");
		n = sc.nextInt();
		for (int i = n; i>=1; i--) {
			System.out.print(" "+i+" ");
		}
		sc.close();
	}

}
