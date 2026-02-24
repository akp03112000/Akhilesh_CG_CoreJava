package String;

public class CountVowelsInString {
	public static void main(String[] args) {
		String s = "Akhilesh";
		String s1 = s.toLowerCase();
		int count =0;
		
		for(int i=0;i<s1.length();i++) {
			char ch =s1.charAt(i);
			
			if(ch =='a' ||ch =='e' || ch == 'i' || ch=='o' || ch=='u') {
				count++;
			}
			
			
			
		
		}
		System.out.println(count);
			
	}

}
