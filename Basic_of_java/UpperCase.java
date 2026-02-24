// wap to check to where the given character is upper case...
package Basic_of_java;

import java.util.Scanner;
class UpperCase
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter character: ");
  char a=sc.next().charAt(0);
  String result= a>='A' && a<='Z' ? "UPPERCASE" :
                 a>='a' && a<='z' ? "LOWERCASE" :
                 a>= 0  && a<= 9 ? "DIGITS" : "SPECIAL CHARACTER";
  

  


                               
                         

        
  System.out.println(result);
}
}