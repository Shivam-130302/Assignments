/**
 * 
 */
package forloop.com.assignment_part3;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a Java program to print the factorial series (1!, 2!, 3!, … n!). 
 */
public class Program_53 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter the any no. to find the factorial series");
		n = sc.nextInt();
		int num = 1;
		for(int i=1; i<=n; i++) {
			num = num*i;
			System.out.println(num +" ");
		}
		
		
		sc.close();
	}

}
