// take two numbers and print the largest  one...

package phase1_Level_1;

import java.util.Scanner;
public class problem_6 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the 1st number: ");
		int n1 = sc.nextInt();
		
		System.out.println("Enter the 2nd number: ");
		int n2 = sc.nextInt();
		
		System.out.println((n1>n2)? n1 : n2);
		
		
	}

}
