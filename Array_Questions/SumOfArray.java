// WAP to find the sum and average of elements in an array
package Array_Questions;

import java.util.Scanner;
class SumOfArray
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

	int sum=0;
	int avg=0;
	for(int i= 0; i<=a.length-1;i++){
	
	sum+=a[i];
	avg=(sum/n);
	
}
System.out.println("sum of the elements is: "+sum);
System.out.println("average of the elements is: "+avg);

  
} 
 
}