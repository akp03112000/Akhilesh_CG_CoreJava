// take marks(0-100) and print the corresponding grade (A/B/C/D/F)

package phase1_level_2;

import java.util.Scanner;
public class problem_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter marks: Should be in between 1 to 100: ");
		int n = sc.nextInt();
		
		if(n >= 90 && n<=100) {
			System.out.println("A Grade");
		}else if(n >= 80 && n<=89) {
			System.out.println("B Grade");
		}else if(n >=60 && n<=79) {
			System.out.println("C Grade");
		}else if(n >=33 && n<= 59) {
			System.out.println("D Grade");
		}else {
			System.out.println("F Grade");
		}
		
	
	}

}
