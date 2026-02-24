package m1_Practise_Questions;
/*Strings
1. Word Wand — A Language Model

Problem Description

Word Wand is a language model trained to perform sentence manipulation.

The user provides a sentence, and the program must:

Count the number of words.

If the number of words is even, reverse the order of words.

If the number of words is odd, reverse the letters of each word.

If the sentence contains characters other than alphabets and spaces → print:
*/
import java.util.Scanner;

public class string_Question1 {
	public static void wordCount(String a) {
		int count =0;
		boolean inword= false;
		//String ouput=" ";
		for(int i=0;i<a.length();i++) {
			char ch =a.charAt(i);
			if(ch!=' ' && inword == false) {
				count++;
				inword=true;
			}else if(ch==' '){
				inword =false;
			}
		}
		//System.out.println(count);
		
		if(count%2==0) {
			
			
		}
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the sentence: ");
		String input =sc.nextLine();
		
		wordCount(input);
		
		
		
	}
	

}
