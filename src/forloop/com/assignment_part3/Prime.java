package forloop.com.assignment_part3;

public class Prime {
	public static void main(String[] args) {
		
		int counter;
		for (int num=2; num<=100; num++) {
			counter=0;
			for(int i=1; i<=100; i++ ) {
				if(num%i==0) {
					counter++;
				}
			}
			if(counter==2) {
				System.out.print(num+" ");
			}  
		}
	}

}
