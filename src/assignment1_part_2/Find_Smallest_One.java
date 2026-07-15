/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-.  Write a program to accept two number and find smallest no.  
 */
public class Find_Smallest_One {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		int a , b;
		System.out.println("Enter the A value :- ");
		a = sc.nextInt();
		System.out.println("Enter the B value :- ");
		b = sc.nextInt();
		if (a<b ) {
			System.out.println("A is smallest no. :- "+a);
		}else
			System.out.println("B is smallest no :-"+b);
		
		sc.close();
	}

}
