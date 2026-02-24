// WAP to print table 
package Basic_of_java;

import java.util.Scanner;
class Table
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  number: ");
  int number =sc.nextInt();

  
  int count =1;

  while(count<=10){
	number=number *count;
	count++;
		
	}
	System.out.println(number);
  
}
}