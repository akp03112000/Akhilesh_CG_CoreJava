package Regular_Expression;

public class Mobile_Validation {
	public static void main(String[] args) {

        // 1. Mobile Number Validation
        String mobile = "9876543210";
        String mobileRegex = "^[6-9]\\d{9}$";

        if (mobile.matches(mobileRegex)) {
            System.out.println("Valid Mobile Number");
        } else {
            System.out.println("Invalid Mobile Number");
        }
	}

}
