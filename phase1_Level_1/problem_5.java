// check if the given year is leap year


package phase1_Level_1;

import java.util.Scanner;
public class problem_5 {
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter the year: ");
	 int n = sc.nextInt();
	 
	 System.out.println((n % 4 == 0 && n % 400 == 0) ? "Leap year" : "Non Leap Year");
		 
		 

}
}	
