/**
 * 
 */
package assignment1_part_2;

/**
 * Author:-shubham mahajan Date:- 23/09/2025 Time:- 17:51:21 Project Name:-Write
 * a Java program to convert kilometers into meters, centimeters, and millimeters
 */
public class Kilometer_To_M_C_MM {
	public static void main(String[] args) {

		double k = 25.600;
		double m = k * 1000;
		double c = k * 100000;
		double mm = k * 1000000l;
		
		if (k > 0) {
			System.out.println("10 kilometer in meter = "+m);
			System.out.println("10 kilometr in centimeter = "+c);
			System.out.println("10 kilometr in millimeters = "+mm);
			
		}
		else 
			System.out.println(" the input is invaild");
		

	}
}
