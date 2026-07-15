/**
 * 
 */
package assignment1_part_2;
import java.util.Scanner;
/**
 * Author:-shubham mahajan
   Date:- 23/09/2025
   Time:- 17:51:21
   Project Name:- Write a program to accept a character and check whether it is a vowel or consonant. 
 */
public class Find_Char_Vowels {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char n;
		System.out.println("Enter the any char :- ");
		n = sc.next().charAt(0);
		switch(n) {
		case 'a' :System.out.println("a is vowel");break;
		case 'e' :System.out.println("e is vowel");break;
		case 'i':System.out.println("i is vowel");break;
		case 'o':System.out.println("o is vowel");break;
		case 'u':System.out.println("u is vowel");break;
		default :System.out.println("The char is Consonant");break;
		}
		if ( n == 'a' || n =='e' || n =='i' || n == 'o' || n =='u') {
			System.out.println("this is vowel");
		}else
			System.out.println("the is consonant");
		
		sc.close();
		
	}

}
