// take three numbers and print the largest

package phase1_Level_1;

import java.util.Scanner;
public class problem_8 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the 1st number: ");
		int n1 = sc.nextInt();
		System.out.println("Enter the 2nd number: ");
		int n2 = sc.nextInt();
		System.out.println("Enter the 3rd number: ");
		int n3 = sc.nextInt();
		
		System.out.println((n1 > n2 && n1 >n3) ? n1 :
			(n2> n3) ? n2:n3);
		
	}
	

}
