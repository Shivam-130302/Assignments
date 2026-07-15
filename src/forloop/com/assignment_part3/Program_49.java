/**
 * 
 */
package forloop.com.assignment_part3;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Fibonacci Series 0 1 1 2 3 5 8 13 21.
 */
public class Program_49 {
	public static void main(String[] args) {
		int a =0 ,b= 1 ,temp=0;
		for(int i=0; i<=9; i++) {
			System.out.print(temp+" ");
			temp= a+b;
			b=a;
			a=temp;
			
		}
		
	}

}
