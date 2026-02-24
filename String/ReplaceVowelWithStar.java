package String;

public class ReplaceVowelWithStar {
	public static void main(String[] args) {
		String s = "Akhilesh";
		String s1 = s.toLowerCase();
		String s2 =" ";
		//char[] arr;
		
		for(int i =0; i<s1.length();i++) {
			char ch = s1.charAt(i);
			
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch =='u') {
				s2+='*';
				
			}else {
				s2+=ch;
			}
		}
		
		char[] arr=s2.toCharArray();
		System.out.println(arr);
}

}
