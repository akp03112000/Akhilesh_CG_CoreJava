package assessment;

import java.util.Scanner;

class Name {

    private String firstName;
    private String middleName;
    private String lastName;

    // Default constructor
    Name() {
        this("Unknown");
    }

    // Constructor with first name
    Name(String firstName) {
        this(firstName, "", "");
    }

    // Constructor with first & last name
    Name(String firstName, String lastName) {
        this(firstName, "", lastName);
    }

    // Constructor with first, middle & last name
    Name(String firstName, String middleName, String lastName) {
        this.firstName = validateName(firstName);
        this.middleName = validateName(middleName);
        this.lastName = validateName(lastName);
    }

    // Validation logic
    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }
        name = name.trim();
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }

    // Display full name
    public void displayName() {
        String fullName = firstName;

        if (!middleName.isEmpty()) {
            fullName += " " + middleName;
        }
        if (!lastName.isEmpty()) {
            fullName += " " + lastName;
        }

        System.out.println("Full Name: " + fullName);
    }
}


/*public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Middle Name (Press Enter if none): ");
        String middle = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        Name userName;

        // Using constructor overloading based on input
        if (middle.isEmpty()) {
            userName = new Name(first, last);
        } else {
            userName = new Name(first, middle, last);
        }

        userName.displayName();
        sc.close();
    }
}
*/
