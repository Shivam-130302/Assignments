/**
 * 
 */
package assignment_1;
import java.util.Scanner;


/**
 * Author:-shubham mahajan
   Date:- 21/09/2025
   Time:- 17:51:21
   Project Name: Write a Java program to convert temperature from Fahrenheit to Celsius.
                 °C = (°F - 32) / 1.8
 */
public class Temperature_Conversation2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double f , d;
		System.out.println("Enter the temperature in fehrenheit");
		f = sc.nextDouble();
		
		System.out.println("Temperature in Fahrenheit :- "+f+"°C");
		d = (f - 32) / 1.8;
		System.out.println("Temperature in Celsius :-"+d+"°C");
		
		sc.close();
		
	}

}
