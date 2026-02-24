// WAP to check the nuber is positive or negative
package Basic_of_java;

import java.util.Scanner;
class PositiveNegative
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the number: ");
  int number =sc.nextInt();
  String  res;
  if(number>0)
	res="Positive";
  else
 	res="Negative";
  System.out.println("The given number is: "+res);
  
}
}

   