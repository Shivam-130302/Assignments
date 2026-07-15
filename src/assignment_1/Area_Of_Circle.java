/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Auther:-shubham mahajan
   Date:- 21/09/2025
   Time:- 18:15:21
   Project Name:- Write a program to accept the radius and find area of circle.
 */
public class Area_Of_Circle {
	public static void main(String[] args) {
		double r, area ;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Redius");
		r = sc.nextInt();
		
		area = Math.PI*r*r;
		System.out.println("The Area of circle :-"+area);
		sc.close();
		
	}
	

}
