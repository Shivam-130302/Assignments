/**
 * 
 */
package assignment1_part_2;

import java.util.Scanner;

/**
 * Auther:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name:-Write a Java program to calculate compound interest. 
	
 */
public class Compound_Interest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double p , r , t , ci , amount;
		System.out.println("Enter the principal amount");
		p = sc.nextInt();
		System.out.println("Enter the rate");
		r = sc.nextInt();
		System.out.println("Enter the time");
		t = sc.nextInt();
		amount = p*Math.pow((1+r/100),t);
		ci = amount - p;
		if(p>0 && r>0 && t>0 ) {
			System.out.println("the simple interest is :- "+ci);
			System.out.println("Total amount = "+amount  );
		}else {
			System.out.println("the input is Invailed");
		}
		
		
		sc.close();
		
	}

}
