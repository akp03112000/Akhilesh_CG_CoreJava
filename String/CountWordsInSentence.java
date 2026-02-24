package String;

public class CountWordsInSentence {
	public static void main(String[] args) {
		String s1= "Akhilesh is good boy";
		int count =1;
		
		for(int i = 0; i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch == ' ') {
				count++;
			}
		}
		System.out.println(count);
	}

}
