// WAP pin no. validation, amount must be 100 and 1000, amount <=total balance, message
package Basic_of_java;

import java.util.Scanner;
class Validation
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);
  int pin = 1234;
  
  System.out.println("WELCOME TO OUR BANKING SYSTEM!!");
  System.out.print("Enter pincode: ");
  int pincode = sc.nextInt();
  if(pin == pincode){
 	System.out.println("Successfully login!!");
	int balance = 100000;
	System.out.println("Your balance is: " +balance);
	System.out.println("Withdrwal Amount must be multiple of 100 and 1000 ");
	System.out.println("Enter amount to withdraw: ");
	int WithdrawlAmount = sc.nextInt();
	if(WithdrawlAmount >balance){
		System.out.println("Low balance");
	}else{
		balance=balance-WithdrawlAmount;
		System.out.println("Remaining balance is: "+ balance);
		System.out.println("Thank you for visiting!!!");
		
	}
	}
  else{
	System.out.println("Invalid pin");
       }
    

  
}
}