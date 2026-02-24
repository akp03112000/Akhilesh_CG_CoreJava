//WAP to find sum of natural number
package Basic_of_java;

import java.util.Scanner;
class SumOfNatural
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  startnumber: ");
  int startnumber =sc.nextInt();

  System.out.println("Enter the  endnumber: ");
  int endnumber =sc.nextInt();
  int count =0;

  for(int i =startnumber; i<= endnumber; i++){
	count+=i;

}





	System.out.println("The sum of number is: "+ count);
  
	
  
  
}
}