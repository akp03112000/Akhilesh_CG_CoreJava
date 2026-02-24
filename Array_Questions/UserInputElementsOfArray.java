//WAP to take input element of array elements and print, than reverse and print
package Array_Questions;

import java.util.Scanner;
class UserInputElementsOfArray
{

  public static void main(String[] args)
 {
	Scanner sc =new Scanner(System.in);

  	System.out.println("Enter the number of element:  ");
  	int n =sc.nextInt();
	
	int[] a= new int[n];

	for(int i =0; i<a.length;i++){
		a[i] = sc.nextInt();
	
}

	
	for(int i= 0; i<=a.length-1;i++){
	System.out.println(a[i]);
}

  
} 
 
}