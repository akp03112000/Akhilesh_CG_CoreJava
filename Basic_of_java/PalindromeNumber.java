// WAP to method to check the given number is palindrome or not
package Basic_of_java;

import java.util.Scanner;
class PalindromeNumber
{
	static String isPalindrome(int n){
	int rev= 0;
	int temp =n;
 	while(temp>0){
		rev =rev*10+temp%10;
		temp/=10;
		}
return n == rev ? "Palindrme" : "NotPalindrme";
	
	
	
	
}


  public static void main(String[] args)
 {
	Scanner sc =new Scanner(System.in);

  System.out.println("Enter the Number: ");
  int number =sc.nextInt();

  String res=isPalindrome(number);
  
  System.out.println(res);	
}
}