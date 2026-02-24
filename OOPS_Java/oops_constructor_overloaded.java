package OOPS_Java;

public class oops_constructor_overloaded {

    String name;

    // Constructor 1: Only First Name
    oops_constructor_overloaded(String firstName) {
        name = firstName;
    }

    // Constructor 2: First + Last Name
    oops_constructor_overloaded(String firstName, String lastName) {
        name = firstName + " " + lastName;
    }

    // Constructor 3: First + Middle + Last Name
    oops_constructor_overloaded(String firstName, String middleName, String lastName) {
        name = firstName + " " + middleName + " " + lastName;
    }

    void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        oops_constructor_overloaded p1 = new oops_constructor_overloaded("Akhilesh");
        oops_constructor_overloaded p2 = new oops_constructor_overloaded("Akhilesh", "Prajapati");
        oops_constructor_overloaded p3 = new oops_constructor_overloaded("Akhilesh", "Kumar", "Prajapati");

        p1.display();
        p2.display();
        p3.display();
    }
}

