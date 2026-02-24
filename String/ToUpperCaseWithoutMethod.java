package String;

public class ToUpperCaseWithoutMethod {
	public static void main(String[] args) {
		String s = "Akhilesh";
		String s1 ="";
		
		for(int i =0; i<s.length();i++) {
			char ch =s.charAt(i);
			
			if(ch >='a' && ch <='z') {
				s1+= (char)(ch-32);
			}else {
				s1+=(char)(ch);
			}
		}
		System.out.println(s1);
		
		
	}

}
