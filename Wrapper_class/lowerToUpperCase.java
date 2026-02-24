package Wrapper_class;

import java.util.Scanner;


public class lowerToUpperCase {
	
	 public static  char lowerToUpper(char a) {
		if( Character.isAlphabetic(a) && Character.isLowerCase(a)) {
			return Character.toUpperCase(a);
		}else {
			return a;
		}
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the character: ");
		char c = sc.next().charAt(0);
		
		System.out.println(lowerToUpper(c));
		
		
	}

}
