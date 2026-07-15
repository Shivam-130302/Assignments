/**
 * 
 */
package forloop.com.assignment_part3;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-Write a Java program to print the multiplication tables from 1 to 10. 
 */
public class Table_1_TO_10 {
	public static void main(String[] args) {
		int i , j;
		for (i = 1; i<=10; i++) {
			for(j = 1; j<=10; j++) {
				System.out.println(j*i);
			}
			System.out.println(" ");
		}
	}

}
