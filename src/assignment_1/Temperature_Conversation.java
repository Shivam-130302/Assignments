/**
 * 
 */
package assignment_1;

import java.util.Scanner;

/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 19:15:21
   Project Name:- Write a Java program to convert temperature from Celsius to Fahrenheit. 
                  
 */
public class Temperature_Conversation {
	public static void main(String[] args) {
		//	(0°C × 9/5) + 32 = 32°F
		Scanner sc = new Scanner(System.in);
		double d , f;
		System.out.println("Enter the temperature in Celsius");
		d = sc.nextDouble();
		
		System.out.println("Temperature in Degree Celsius :- "+d+"°C");
		f = (d * 9/5) + 32;
		
		System.out.println("Temperature in  Fahrenheit :- "+f+"°F");
		
		
		
		
		
		sc.close();
		
		
	}

}
