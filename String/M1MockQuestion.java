package String;
import java.util.*;
import java.util.LinkedHashSet;
public class M1MockQuestion {
	
	static String processString(String str, int k){
		
		String str1= new StringBuilder(str).reverse().toString();
		
		StringBuilder sb = new StringBuilder();
		for(int i =0;i<=str1.length()-1;i++) {
			char ch =str1.charAt(i);
			switch(ch){
			case 'a':sb.append('e');break;
			case 'e': sb.append('i'); break;
            case 'i': sb.append('o'); break;
            case 'o': sb.append('u'); break;
            case 'u': sb.append('a'); break;
            case 'A': sb.append('E'); break;
            case 'E': sb.append('I'); break;
            case 'I': sb.append('O'); break;
            case 'O': sb.append('U'); break;
            case 'U': sb.append('A'); break;
            default: sb.append(ch);
				
			}
			
		}
		
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		
		for(char c : sb.toString().toCharArray()) {
			set.add(c);
		}
		
		StringBuilder sb1 = new StringBuilder();
		for(char c: set) {
			sb1.append(c);
		}
		
		String str2= sb1.toString();
		
		
		
		int length = str2.length();
		
		if(length==0) {
			return str2;
		}else {
			k =k%length;
			
			return str2.substring(length-k)+str2.substring(0,length-k);
			
		}
		
	} 



public static void main(String[] args) {
	M1MockQuestion m1 = new M1MockQuestion();

	System.out.println(M1MockQuestion.processString("Akash",6));
}
}
