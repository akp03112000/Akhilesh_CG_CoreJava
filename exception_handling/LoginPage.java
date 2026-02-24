package exception_handling;

import java.util.Scanner;
public class LoginPage {
	

	    void validate(String username, String password) throws InvalidUserNamePasswordException {

	        if (username == null || username.isEmpty()) {
	            throw new InvalidUserNamePasswordException("Username cannot be empty");
	        }

	        if (password == null || password.length() < 6) {
	            throw new InvalidUserNamePasswordException("Password must be at least 6 characters");
	        }

	        // Dummy credentials
	        if (username.equals("admin") && password.equals("admin123")) {
	            System.out.println("✅ Login Successful");
	        } else {
	            throw new InvalidUserNamePasswordException("❌ Invalid username or password");
	        }
	    }
	



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        LoginPage login = new LoginPage();

        try {
            login.validate(username, password);
        } catch (InvalidUserNamePasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}

	

