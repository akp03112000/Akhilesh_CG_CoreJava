package phase1_Level_1;

import java.util.Scanner;

public class problem_7 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the temperature: ");
		int n  = sc.nextInt();
		
		
		System.out.println((n>=60) ? "HOT" :
			(n<60 && n>=25) ? "WARM" :"COLD");
				
	}

}
