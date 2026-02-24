package String;

public class ReverseUsingStringBuilder {
	public static void main(String[] args) {
	
	String s1 = "Akhilesh";
	
	StringBuilder sb = new StringBuilder(s1);
	
	StringBuilder sb1 = sb.reverse();
	
	System.out.println(sb1);
	

}
}
