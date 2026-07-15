/**
 * 
 */
package forloop.com.assignment_part3;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-Write a Java program to print all factors of a given number. 
 */
public class Factor_of_Number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter the number");
		n = sc.nextInt();
		for (int i=1; i<=n; i++) {
			if (n%i==0) {
				System.out.print(" "+i+" ");
			}
			
			
			
		}
	sc.close();
}

}
