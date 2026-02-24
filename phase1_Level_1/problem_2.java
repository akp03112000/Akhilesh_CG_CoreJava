// check if a number is even or odd;;

package phase1_Level_1;

import java.util.Scanner;
public class problem_2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n =sc.nextInt();
		if(n%2==0) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
		}
		 
	}

}
