// WAP to find power of the number....
package Basic_of_java;

import java.util.Scanner;
class PowerOfNumber
{
	static int power(int base, int power){
	int res = 1;
	for(int i =0; i<power; i++){
	res *=base;
 	
}
return res;
	
	
}


  public static void main(String[] args)
 {
	Scanner sc =new Scanner(System.in);

  System.out.println("Enter the base: ");
  int base =sc.nextInt();

  System.out.println("Enter the power: ");
  int power =sc.nextInt();

  int res=power(base, power);
  
  System.out.println(res);	
}
}