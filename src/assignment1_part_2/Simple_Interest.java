/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-Write a Java program to calculate simple interest. 
 */
public class Simple_Interest {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int p , r , t , si;
	System.out.println("Enter the principal amount");
	p = sc.nextInt();
	System.out.println("Enter the rate");
	r = sc.nextInt();
	System.out.println("Enter the time");
	t = sc.nextInt();
	si = p*r*t/100;
	if(p>0 && r>0 && t>0 ) {
		System.out.println("the simple interest is :- "+si);
	}else {
		System.out.println("the input is Invailed");
	}
	
	
	sc.close();
	
}
	

}
