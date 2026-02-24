package Regular_Expression;

public class Email_Validation {
	public static void main(String[] args) {
		String email = "akhilesh@gmail.com";
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z]+\\.[a-zA-Z]{2,}$";

        if (email.matches(emailRegex)) {
            System.out.println("Valid Email ID");
        } else {
            System.out.println("Invalid Email ID");
        }
	}

}
