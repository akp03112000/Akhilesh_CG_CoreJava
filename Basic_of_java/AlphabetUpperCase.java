
// WAP to check alphabet if it is ,check it is upper case , lower case 
package Basic_of_java;

import java.util.Scanner;
class AlphabetUpperCase
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter character: ");
  char ch=sc.next().charAt(0);
    

  String res= "not alphabet";
  if(ch>='A' && ch<='Z' || ch>='a' && ch<='z')
{
   	if(ch>='A' && ch<='Z')
	res ="Uppercase";
	else
	res="Lowercase";
}
 
        
  System.out.println(res);
}
}