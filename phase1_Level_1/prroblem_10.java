// take a character and check whether its upper case, lower case, a digit or aspecial character...

package phase1_Level_1;

import java.util.Scanner;
public class prroblem_10 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the character: ");
		 char alpha = sc.next().charAt(0);
		 
		 if(alpha >= 'a' && alpha <= 'z' || alpha >= 'A' && alpha <= 'Z') {
			 System.out.println("Charater is Alphabet");
		 }
		 else if(alpha >=0 && alpha <=10000) {
			 System.out.println("Character is digit");
			 
		 }else {
			 System.out.println("Character is special character");
		 }
		
	}

}
