// check if one of two given numbers is a multiple of the other...

package phase1_level_2;

import java.util.Scanner;
public class problem_4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the num1: ");
		int num1 =sc.nextInt();
		System.out.println("Enter the num2: ");
		int num2 =sc.nextInt();
		
		if(num1 % num2 == 0 || num2% num1==0) {
			System.out.println("Given numbers is multiple of the others");
			
		}else {
			System.out.println("Not multiple");
		}
	}

}
