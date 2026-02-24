// WAP to check the mobile nuber is valid or not and number should be Indian

package Basic_of_java;
import java.util.Scanner;
class ValidNumber
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  Mobile Number: ");
  long number =sc.nextLong();

  int count =0;
  long temp = number;
  

  while(temp>0){
	temp=temp/10;
	count++;
}
System.out.println("The count of number is: "+ count);

	
if(count == 10){
 	long rem = number/1000000000L;
	System.out.println(rem);
	if(rem>=6 && rem<=9){
		System.out.println("Valid number");
	}else{
		System.out.println("Invalid number");
	
	}
}else{
	System.out.println("Invalid number");
	
}

 

	
}
}