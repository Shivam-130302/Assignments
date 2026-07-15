/**
 * 
 */
package forloop.com.assignment_part3;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-Write a Java program to calculate the power of a number (a^b).
 */
public class Calculate_Power_ab {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a , b , result;
		System.out.println("Enter the base value ");
		a = sc.nextInt();
		System.out.println("Enter the exponent");
		b = sc.nextInt();
		result = 1;
		for(int i = 1; i<=b; i++) {
			result = result*a;
			
		}
		System.out.println(a + " raised to the power " + b + " is: " + result);
		
		sc.close();
	}
	

}
