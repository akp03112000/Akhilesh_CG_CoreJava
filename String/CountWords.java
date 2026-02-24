package String;

public class CountWords {
	public static void main(String[] args) {
		
		
		
		
		String s= " Dinesh is boyfriend of Priyanshu ans some time also of Pukhraj and earlier He is knowwn as husband of Sakshi";
		String s1 = s.toLowerCase()
;		for(int i =0; i <= s1.length();i++) {
			char ch =s1.charAt(i);
			if(ch >='a' && ch<='z')  {
				System.out.println("Invalid sentence");
			}else {
		
		
		String sb = new StringBuilder(s1).reverse().toString();
		System.out.println(sb);
	
		String[] arr  = sb.trim().split(" ");	
		System.out.println(arr.length);
		}
			
		}
		

}
}
