/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a program to accept a day of week(int) and display the weekday (e.g – day=4 → 
                  Thursday) (use switch case).
 */
public class Find_Weekday {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		System.out.println("Enter the no. between 1 to 7");
		 a = sc.nextInt();
		switch(a) {
		case 1 :System.out.println("Sunday"); break;
		case 2 :System.out.println("Monday"); break;
		case 3 :System.out.println("Tuesday"); break;
		case 4 :System.out.println("Wednesday"); break;
		case 5 :System.out.println("Thursday"); break;
		case 6 :System.out.println("Friday"); break;
		case 7 :System.out.println("Saturday"); break;
		default:System.out.println("invalid no.");
		}
		
		
		sc.close();
		
		
	}

}
