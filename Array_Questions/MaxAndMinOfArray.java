// WAP to find maximum and minimum element of array...

package Array_Questions;

import java.util.Scanner;
class MaxAndMinOfArray
{
	public static void MaxAndMin(int[] a){
	int max= a[0];
	int min =a[0];
	
	for(int i =1;i<a.length;i++){
	if(a[i] < max){
	max= a[i];
}
	if(a[i] > min){
	min =a[i];
}
}
	System.out.println("The maximum element is: " + max);
	
	System.out.println("The miminum element is: " + min);
}

  public static void main(String[] args)
 {
	Scanner sc =new Scanner(System.in);

  	System.out.println("Enter the number of element:  ");
  	int n =sc.nextInt();
	
	int[] a= new int[n];

	for(int i =0; i<a.length;i++){
		a[i] = sc.nextInt();
	
}

	MaxAndMin(a);
} 
 
}