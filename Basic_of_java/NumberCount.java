// WAP find the count of the given number


package Basic_of_java;

import java.util.Scanner;
class NumberCount
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  number: ");
  int number =sc.nextInt();

  
  int count =0;

  while(number>0){
	number=number/10;
	count++;
	
	
}
	
	System.out.println("The count of number is: "+count);
  
	
  
  
}
}