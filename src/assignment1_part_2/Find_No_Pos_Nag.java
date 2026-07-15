/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a program to accept a number and find it Zero, Positive or Negative.
 */
public class Find_No_Pos_Nag {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n ;
		System.out.println("Enter the Number :- ");
		n = sc.nextInt();
		if(n>0) {
			System.out.println("The no. is positive :- "+n);
		}else if (n == 0) {
			System.out.println("this is constant not a positive or nagetive "+n);
		}else
			System.out.println("The no. is nagetive");
		
		sc.close();
	}

}
