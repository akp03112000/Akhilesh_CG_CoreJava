// check if a number is divisible by 5...

package phase1_Level_1;

import java.util.Scanner;
public class problem_3 {
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number: ");
	int n =sc.nextInt();
	if(n%5==0) {
		System.out.println("Divisible by 5");
	}
	else {
		System.out.println("Not Divisible by 5");
	}
	
	

}
}
