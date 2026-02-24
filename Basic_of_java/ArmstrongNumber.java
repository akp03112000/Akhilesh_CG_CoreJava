// WAP for Armstrong number
package Basic_of_java;

import java.util.Scanner;

class ArmstrongNumber
{
	// method to find power....
	static int sum =0;
	public static int power(int base, int power){
	int res = 1;
	for(int i =0; i<power; i++){
	res *=base;
 	
}
	return res;	
}
	
	// method to find count of digit....
	public static int countDigit(int n){
	int count=0;
	int temp=n;
	//int sum= 0;
	while(temp>0){
		count++;
		temp =  temp/10;
}
	return count;
}

	public static String isArmstrong(int n){
	int countOfDigit  =  countDigit(n);
	while(n!=0){
	int rem= n%10;
	//int sum =0;
	sum = sum+power(rem,countOfDigit);
}
	return sum ==n ? "Armstrong" : "NotArmstrong";

}




  public static void main(String[] args)
 {
	Scanner sc =new Scanner(System.in);

  System.out.println("Enter the number: ");
  int n =sc.nextInt();

  
  String res=isArmstrong(n);

  System.out.println(res);	
}
}