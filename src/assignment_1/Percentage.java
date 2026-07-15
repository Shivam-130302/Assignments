/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 18:25:21
   Project Name:-Write a program to accept marks of 5 subjects, calculate total, average, and display 
                 percentage. 
 */
public class Percentage {
	public static void main(String[] args) {
		double s1 , s2 , s3 , s4 , s5 , sum , percentage;
		//final int total_subject_marks = 500;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the subject 1 ");
		s1 = sc.nextInt();
		
		System.out.println("Enter the subject 2 ");
		s2 = sc.nextInt();
		
		System.out.println("Enter the subject 3 ");
		s3 = sc.nextInt();
		
		System.out.println("Enter the subject 4 ");
		s4 = sc.nextInt();
		
		System.out.println("Enter the subject 5 ");
		s5 = sc.nextInt();
		
		sum = s1+s2+s3+s4+s5 ;
		percentage =sum/5;
		
	    // percentage = sum/total_subject_marks*100;
		
		System.out.println("The percentage of student is :-  "+percentage);
		sc.close();
		
		
	}

}
