/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a Java program to convert hours into minutes and seconds.
 */
public class Convert_Hours_M_S {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double hours;
		System.out.println("Enter the Hours");
		hours = sc.nextDouble();
		double M = hours*60;
		double S = hours * 3600;
		if(hours>0) {
			System.out.println("Hours in min :-"+M);
			System.out.println("Hours in seconds :-"+S);
		}else
			System.out.println("the input is invaild");
		
		sc.close();
	}

}
