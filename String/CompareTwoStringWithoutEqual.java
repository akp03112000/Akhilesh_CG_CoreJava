package String;

public class CompareTwoStringWithoutEqual {
	public static void main(String[] args) {
		String s1 = "Akhilesh";
		String s2 = "Akhilesh";
		
		boolean isres= true;
		
		if(s1.length()== s2.length()) {
			isres= false;
		}else {
		for(int i =0;i<s1.length()-1;i++) {
		if(s1.charAt(i) != s2.charAt(i)) {
			isres =false;
			break;
		}
 	}
		}
	
		if(isres) {
			System.out.println("Strings are equal");
		}else {
			System.out.println("String are not equals");
		}
		

	}
}
