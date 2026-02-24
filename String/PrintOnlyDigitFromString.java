package String;

public class PrintOnlyDigitFromString {
	public static void main(String[] args) {
		String s = "Akh0i3l1e1sh2";
		String s1 = s.toLowerCase();
		String s2 = " ";
		String s3 = " ";
		for(int i =0; i<s1.length();i++) {
			char ch = s1.charAt(i);
			if(ch >= 'a' && ch<='z') {
				s2+=ch;
			}else {
				s3+=ch;
			}
		}
		System.out.println(s3);
		System.out.println(s2);
	}

}
