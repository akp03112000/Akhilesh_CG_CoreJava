package Regular_Expression;

public class Demo {
	
	    public static void main(String[] args) {

	        String input = "12345";

	        // Regex: one or more digits
	        String regex = "\\d+";

	        if (input.matches(regex)) {
	            System.out.println("String contains only digits");
	        } else {
	            System.out.println("String does NOT contain only digits");
	        
	    }
	}


}
