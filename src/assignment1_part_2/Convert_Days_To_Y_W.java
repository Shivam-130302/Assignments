/**
 * 
 */
package assignment1_part_2;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name:- Write a Java program to convert days into years, weeks, and days.
 */
public class Convert_Days_To_Y_W {
	public static void main(String[] args) {
		double days = 25;
		double Y = days/365;
		double W = days/7;
		
		if (days>0) {
			System.out.println("days coverted to years :-"+Y);
			System.out.println("days converted to weeks :-"+W);
			
		}else
			System.out.println("the input is invaild");
	}

}
