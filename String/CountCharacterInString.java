package String;

public class CountCharacterInString {
	public static void main(String[] args) {
		String s1 = "Akhiles kumar";
		int count=0;
		
		for(int i =0; i<s1.length()-1; i++) {
			count++;
		}
		System.out.println(count);
	}

}
