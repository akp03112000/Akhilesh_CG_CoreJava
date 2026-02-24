package Wrapper_class;

import java.util.Scanner;

public class palindrome {
	
	public static String isPalindrome(int num) {
		return Integer.parseInt(new StringBuilder(num+"").reverse().toString())==num ? "Palindrome": "Not Palindrome";
				}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		
		
		System.out.println("The given number"+" "+ n +" is : "+isPalindrome(n));
		
		
		
		
	}

}
