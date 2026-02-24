
package Basic_of_java;
import java.util.Scanner;
class MonthCheck
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the month: ");
  int month =sc.nextInt();
  String res;
	if(month>=1 && month <=12){
	switch (month){
	case 2: System.out.println("28/29 days"); break;
	case 4: System.out.println("30 days"); break;
	case 6: System.out.println("30 days"); break;
	case 9: System.out.println("30 days"); break;
	case 11: System.out.println("30 days"); break;
	default: System.out.println("31 days"); break;
	}
	
	
	}
	else{
	System.out.println("Invalid input!!");
	}
  
	
  
}
}