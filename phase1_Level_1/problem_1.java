// Take a number whether and print whether it's positive negative or zero;


package phase1_Level_1;

import java.util.Scanner;

public class problem_1 {
	
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number: ");
	int n =sc.nextInt();
	
	if(n<0) {
		System.out.println("Negative number");
	
	}
	else if(n==0) {
		System.out.println("Zero");
	}
	else {
		System.out.println("Positive number");
	}
	

}
}
