package String;

public class FirstNonRepeatingCharacter {
	public static void main(String[] args) {
		String s1 = "AKASH";
		char ch1 = ' ';
		for(int i =0;i<s1.length()-1;i++) {
			for(int j =i+1;j<s1.length()-1;j++) {
				//char ch = s1.charAt(j);
				if(s1.charAt(i) != s1.charAt(j)) {
					ch1 = s1.charAt(i);
				}
			}
		}
		System.out.println(ch1);
	}

}
