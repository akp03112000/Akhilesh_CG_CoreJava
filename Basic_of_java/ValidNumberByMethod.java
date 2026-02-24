// WAP to check the mobile nuber is valid or not and number should be Indian
package Basic_of_java;

import java.util.Scanner;
class ValidNumberByMethod
{
	static void ValidMobNumber(long n){

	int count =0;
  long temp = n;
  

  while(temp>0){
	temp=temp/10;
	count++;
}

	if(count == 10){
 	long rem = n/1000000000L;
	if(rem>=6 && rem<=9){
		System.out.println("Valid number");
	}else{
		System.out.println("Invalid number");
	
	}
}else{
	System.out.println("Invalid number");
	
}

}

  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  Mobile Number: ");
  long number =sc.nextLong();

  ValidMobNumber(number);
	
}
}