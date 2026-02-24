package String;

public class DuplicatesCharacter {
	public static void main(String[] args) {
		String s1 = "Akhilesh kumar";
		String s2= " ";
		for(int i=0;i<s1.length()-1;i++) {
			for(int j=i+1; j<s1.length()-1;j++) {
				if(s1.charAt(i)== s1.charAt(j)) {
					s2+=s1.charAt(i);
				}
			}
		}
		char[] arr = s2.toCharArray();
		System.out.println(arr);
	}

}
