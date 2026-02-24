// check a number is  divisible by 3 and 5...

package phase1_Level_1;

import java.util.Scanner;
public class problem_4 {
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		
		int n =sc.nextInt();
		
		System.out.println((n%3 == 0 && n%5==0) ? "divisible by 3 and 5 both" : 
			(n%3 != 0 && n%5 ==0)? "divisible by 5 but not by 3":
		
		(n%3 == 0 && n%5!=0) ? "divisible by 3 but not by 5" : "not divisible 3 nor 5");
		
	}

}
