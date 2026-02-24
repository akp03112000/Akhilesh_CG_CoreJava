// WAP to create simple calculator....
package Basic_of_java;


import java.util.Scanner;
class SimpleCalculator
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter Number1: ");
  int a=sc.nextInt();

  System.out.println("Enter Number2: ");
  int b=sc.nextInt();

  
  System.out.println("Enter Operator: ");
  char c=sc.next().charAt(0);
  
  if(c == '+'){
   	int sum = a+b;
	System.out.println(sum);
	}

else if(c == '-'){
   	int sub = a-b;
	System.out.println(sub);
	}

else if(c == '*'){
   	int mul = a*b;
	System.out.println(mul);
	}
	
else{
	int div =a/b;
	System.out.println(div);

  
  }
  

        
  }
}