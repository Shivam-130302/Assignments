/**
 * 
 */
package forloop.com.assignment_part3;

/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:-Generate the series 1 2 3 4 5 4 3 2 1. 
 */
public class Program_50 {
	public static void main(String[] args) {
		for(int i=1; i<=5; i++) {
			System.out.print(i+" ");
		}for(int j=4; j>=1; j--) {
			System.out.print(j+" ");
		}
		System.out.println("----------------------------------------------------------");
		
		for (int k=1; k<10; k++) {
			if(k<=5) {
				System.out.print(k+" ");
			}else{
				System.out.print((10-k)+" ");
			}
		}
	}
	

}
