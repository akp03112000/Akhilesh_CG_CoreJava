//Read 5 input from user which is ineger value using condition..

package Basic_of_java;

import java.util.Scanner;
class Greatestinfive
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter first number: ");
  int a=sc.nextInt();

  System.out.println("Enter second number: ");
  int b=sc.nextInt();
  
  System.out.println("Enter third number: ");
  int c=sc.nextInt();

  System.out.println("Enter fourth number: ");
  int d=sc.nextInt();

  System.out.println("Enter fifth number: ");
  int e=sc.nextInt();

  int greatest = a>b && a>c && a>d && a>e ? a:
                     b>c && b>d && b>e ? b:
                         c>d && c>e ? c:
                             d>e ? d:e;
                               
                         

        
  System.out.println("Greator value among five is: "+greatest);
}
}