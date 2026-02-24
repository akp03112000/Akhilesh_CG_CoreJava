// take a character and check it is vowel or consonant...

package phase1_Level_1;

import java.util.Scanner;

public class problem_9 {
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the alphabet: ");
	
	char alpha = sc.next().charAt(0);
	
	if(alpha == 'a' || alpha == 'e' || alpha == 'O' || alpha == 'U' || alpha == 'i' || alpha == 'o' || alpha == 'u' || alpha == 'A' || alpha == 'E' || alpha == 'I' ) {
		System.out.println("It is Vowel");
	}else {
	
	System.out.println("It is Consonant");
	}
	
}
}
