package assessment;

class Password {

    private String password;

    Password(String password) {
        this.password = password;
        validatePassword();
    }

    void validatePassword() {

        boolean upper = false, lower = false, digit = false, special = false;

        if (password.length() < 14) {
            System.out.println("❌ Password must be at least 14 characters");
            return;
        }

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (ch >= 'A' && ch <= 'Z') upper = true;
            else if (ch >= 'a' && ch <= 'z') lower = true;
            else if (ch >= '0' && ch <= '9') digit = true;
            else special = true;
        }

        if (!upper)
            System.out.println("❌ Password must contain 1 uppercase letter");
        else if (!lower)
            System.out.println("❌ Password must contain 1 lowercase letter");
        else if (!digit)
            System.out.println("❌ Password must contain 1 digit");
        else if (!special)
            System.out.println("❌ Password must contain 1 special character");
        else
            System.out.println("✅ Password is VALID");
    }
}

