/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 18:11:21
   Project Name:-Write a program to accept two integers and find its addition, subtraction, multiplication 
                 and division. 
 */
public class Simple_Calculator {
	public static void main(String[] args) {
		double a , b , add , sub , mul , div ;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the A value");
		a = sc.nextInt();
		
		System.out.println("Enter the B value");
		b = sc.nextInt();
		
		add = a+b;
		System.out.println("The Addition of A and B is :-"+add);
		
		sub = a-b;
		System.out.println("The Substraction of A and B is :-"+sub);
		
		mul = a*b;
		System.out.println("The multiplication  of A and B is :-"+mul);
		
		div = a/b;
		System.out.println("The division of A and B is :-"+div);
		
		
		sc.close();
		
	}

}
