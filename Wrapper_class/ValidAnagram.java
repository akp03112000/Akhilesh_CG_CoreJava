package Wrapper_class;

import java.util.Arrays;

public class ValidAnagram {
	public static String isAnagram(String str1, String str2) {
		if(str1.length()!=str2.length()) {
			return "Not Anagram";
		}
		else {
			str1=str1.toLowerCase();
			str2=str2.toLowerCase();
			char ch1[] =str1.toCharArray();
			char ch2[] =str2.toCharArray();
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			for(int i =0;i<ch1.length;i++) {
				if(ch1[i]!=ch2[i]) {
					return "Not Anagram";
				}
			}
			
			
			}return "Anagram";
		
	}
	public static void main(String[] args) {
		String s1= "akhilesh";
		String s2= "Akhilesh";
		
		System.out.println(isAnagram(s1,s2));
	}

}
