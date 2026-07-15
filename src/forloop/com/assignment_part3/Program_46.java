/**
 * 
 */
package forloop.com.assignment_part3;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Print 1 to 100 numbers prime numbers. 
 */
public class Program_46 {
	public static void main(String[] args) {
         for(int num=1; num<=100; num++) {
        	 int counter=0;
        	 for(int i=1; i<=num; i++) {
        		 if(num%i==0) {
        			 counter++;
        		 }
        		 
        	 }
        	 if (counter==2) {
    			 System.out.println(num+" ");
    		 }
         }
    }
}
