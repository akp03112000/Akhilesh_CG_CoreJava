package String;

public class ToggleCase {
	public static void main(String[] args) {
		String s= "jAvA"; // expected output = JaVa
		
		String s1 = " ";
		
		for(int i =0; i<s.length();i++) {
			char ch = s.charAt(i);
			
			if(ch >='a' && ch<='z' ) {
				ch-=32;
			}else {
				ch+=32;
			}
			s1+=ch;
		}
		System.out.println(s1);
		
		
	}

}
