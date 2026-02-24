package String;

public class RemoveSpecialCharacter {
	public static void main(String[] args) {
		String s = "Akhi@le0311s@$h";
		String s1 = " ";
		String s2=" ";
		
		for(int i =0;i <s.length();i++) {
			char ch = s.charAt(i);
			if((ch >='a' && ch <= 'z') || (ch >='A' && ch <= 'Z') || (ch >= '0' && ch<='9' )){
				s1+=ch;
			}else {
				s2+=ch;
			}
		}
		System.out.println(s1);
		System.out.println(s2);
	}

}
