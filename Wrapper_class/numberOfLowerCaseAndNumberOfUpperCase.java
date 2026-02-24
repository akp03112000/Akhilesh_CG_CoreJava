package Wrapper_class;
import java.util.Scanner;

public class numberOfLowerCaseAndNumberOfUpperCase {
	static int upperCount=0;
	static int lowerCount=0;
	static int spaceCount=0;
	public static void numberofAlphabet(String s) {
		for(int i =0; i<s.length();i++) {
			if(Character.isUpperCase(s.charAt(i))) {
				upperCount++;
			}
			if(Character.isLowerCase(s.charAt(i))) {
				lowerCount++;
			}
			if(Character.isSpace(s.charAt(i))){
				spaceCount++;
			}
		
	}
		System.out.println("Uppercase: "+upperCount);
		System.out.println("Lowercase: "+lowerCount);
		System.out.println("Space : "+spaceCount);
	
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = "Akhilesh Prajapati";
		
	numberofAlphabet(str);
			
		
	}

}
