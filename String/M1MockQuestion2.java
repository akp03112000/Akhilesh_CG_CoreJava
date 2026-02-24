package String;

/*
Problem:::
You are given a sentence.
Perform operations based on the number of words in the sentence.

Rules

The sentence should contain only alphabets and spaces.
Otherwise print:

Invalid Sentence

Count the number of words.

If the number of words is even
→ reverse the order of words

If the number of words is odd
→ reverse characters of each word

Example 1

Input:
Bold action

Output:
Word Count: 2
action Bold


Example 2

Input:
The Sun Shine

Output:
Word Count: 3
ehT nuS enihS


Example 3

Input:
The number 42 is often referred to as the answer to life

Output:
Invalid Sentence

Now your turn.
Write a Java program that:

reads a sentence
validates it
counts words
performs transformation
*/

public class M1MockQuestion2 {
	public void processString(String str) {
		//String matches =;
		if(!(str.matches("[a-zA-Z ]+"))){
			System.out.println("Invalid Sentence");
		}
			else {
		String[] arr = str.trim().split(" ");
		int n = arr.length;
		if(n %2 ==0) {
			for(int i = arr.length-1; i>=0;i--) {
				System.out.print(arr[i]+" ");
			}
		}else {
				for(String w: arr) {
					String rev= new StringBuilder(w).reverse().toString();
					System.out.print(rev+" ");
				
				
			}
		}
		
		}
		
	}
	 public static void main(String[] args) {
		 M1MockQuestion2 m1 = new M1MockQuestion2();
		 
		 String s1 = "good boy akhil";
		 
		 m1.processString(s1);
	 }

}
