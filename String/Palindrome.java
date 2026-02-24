package String;

public class Palindrome {
	public static void main(String[] args) {
		  String str = "123";
		  //System.out.println(str);
		  
		  StringBuilder sb = new StringBuilder(str);
		  //System.out.println(sb);
		  
		  StringBuilder rev =  sb.reverse();
		  //System.out.println(rev);
		  String rev1 = rev.toString();
		  //System.out.println(rev1);
		  System.out.println(str.equals(rev1) ? "Palindrome": "Not palindrome");
	}

}
