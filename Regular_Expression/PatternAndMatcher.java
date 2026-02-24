package Regular_Expression;
import java.util.regex.*;
public class PatternAndMatcher {
	


	    public static void main(String[] args) {
	        Pattern p = Pattern.compile("[\\d]");
	        Matcher m = p.matcher("Java123");

	        while (m.find()) {
	            System.out.println(m.group());
	        
	    }
	}


}
