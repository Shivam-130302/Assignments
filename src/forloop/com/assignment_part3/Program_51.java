/**
 * 
 */
package forloop.com.assignment_part3;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-Generate the series 1 10 100 1000 100 10 1.
 */
public class Program_51 {
	public static void main(String[] args) {
		 int num = 1;
	        for (int i = 1; i <= 7; i++) {
	            System.out.print(num + " ");
	            
	            if (i < 4) {   // first half → multiply by 10
	                num = num * 10;
	            } else {       // second half → divide by 10
	                num = num / 10;
	            }
	        }
	}

}
