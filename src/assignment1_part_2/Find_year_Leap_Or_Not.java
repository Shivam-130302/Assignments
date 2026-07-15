/**
 * 
 */
package assignment1_part_2;

import java.util.Scanner;

/**
 * Auther:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name:- Write a program to accept a year check whether it is Leap Year or not. 
 */
public class Find_year_Leap_Or_Not {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int year;
		System.out.println("Enter year :- ");
		year = sc.nextInt();
		if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    System.out.println(year + " is a Leap Year.");
                } else {
                    System.out.println(year + " is NOT a Leap Year.");
                }
            } else {
                System.out.println(year + " is a Leap Year.");
            }
        } else {
            System.out.println(year + " is NOT a Leap Year.");
        }
		
		sc.close();
	}
	

}
