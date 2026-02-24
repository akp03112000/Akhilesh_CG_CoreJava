// WAP to print odd numbers 1 to 20
package Basic_of_java;

import java.util.Scanner;
class OddNumbers
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  startnumber: ");
  int startnumber =sc.nextInt();

  System.out.println("Enter the  endnumber: ");
  int endnumber =sc.nextInt();
  int count =0;

  while(startnumber<= endnumber){
	if(startnumber % 2 != 0){
	System.out.println(startnumber);
	count++;
}
	startnumber++;
	



}
	System.out.println("The count of number is: "+count);
  
	
  
  
}
}
