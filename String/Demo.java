package String;
import java.util.*;

public class Demo {
	
	public static void main(String[] args) {
		String s1 ="Akhilesh";
		String s2 = new String("Akhil2");
		
		
		
		StringBuilder s3 = new StringBuilder("Akhil"); 
		
		StringBuffer s4 =new StringBuffer("Akhil1");
		
		 String s5=s1.concat("Kumar");
		 
		 
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);
		
		System.out.println(s1.length()); //to find the length of the String
		System.out.println(s1.charAt(2)); // to find the character at i index
		System.out.println(s1.toUpperCase()); // to change to upercase
		System.out.println(s1.toLowerCase()); // to change to lower case
		System.out.println(s1.contains("khi")); // to change given substring is availabe or not
		System.out.println(s1.substring(0,2)); // to fetch the substring between given substring
		System.out.println(s1.replace("ak","AK")); // to replace string with another string
		System.out.println(s1.split("akhl")); 
		System.out.println(s5.trim());
		
	}

	
	
	
	

}
