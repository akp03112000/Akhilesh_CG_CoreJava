// Reverse a number using for loop
package Basic_of_java;

import java.util.Scanner;
class ReverseByLoop
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the number: ");
  int number =sc.nextInt();

  int temp = number;

  
  int result =0;

  for(int i =0; temp>0;temp/=10){
	
	result =result *10+(temp%10);
}





	System.out.println("The reverse of number is: "+ result);
  
	
  
  
}
}