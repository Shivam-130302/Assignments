package assignment_1;

public class LeapYear {
	
	public static void main(String[] args) {
		
		int year = 2004;
		//(year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)
		if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
			System.out.println(year + " is leap year ");
		} else {
			System.out.println(year+ " is not leap year");
		}
	}

}
