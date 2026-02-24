package method_overiding;

import java.util.Scanner;
public class ATM {
	static double amount = 100000;
	
	static int pin = 1234;
	
	public  static void Withdraw(double amount1) {
		System.out.println("WELCOME TO OUR BANKING SYSYTEM!!");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the pin: ");
		int enteredPin =sc.nextInt();
		
		if(enteredPin== pin) {
		
			double withdrawAmount = amount;
		
			if(withdrawAmount <= 10000) {
			
		
					double RemainingAmount = amount-= withdrawAmount;
		
						amount = RemainingAmount;
						
						System.out.println("Withdraw Successful and Remaining amount is: "+amount);
			}else {
			System.out.println("Please enter the amount less than 10000");
			}
		}else {
			System.out.println("You have enterded wrong pin!!!");
		}
		
		
	}
	public static void main(String[]  args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount to withdraw: ");
		int a = sc.nextInt();
		ATM.Withdraw(a);
	}

}
