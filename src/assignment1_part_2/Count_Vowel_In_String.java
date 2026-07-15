/**
 * 
 */
package assignment1_part_2;



/**
 * Author:-shubham mahajan Date:- 21/09/2025 Time:- 17:51:21 Project Name:-Write
 * a Java program to count the number of vowels in a string.
 */
public class Count_Vowel_In_String {
	public static void main(String[] args) {
		String str = "My name is shiva";
		str = str.toLowerCase();
		int  v = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'|| str.charAt(i) == 'u') {

				v++;

			} else {

				//c++;
			}
		}
		System.out.println("Number of vowels = " + v);
		//System.out.println("Number of cons = " + c);
	}

}
