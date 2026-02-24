package OOPS_Java;

import java.util.Scanner;

public class oops_constructor_overloaded_inputFromUser {

    String name;

    // Constructor 1: First name only
    oops_constructor_overloaded_inputFromUser(String first) {
        name = first;
    }

    // Constructor 2: First + Last
    oops_constructor_overloaded_inputFromUser(String first, String last) {
        name = first + " " + last;
    }

    // Constructor 3: First + Middle + Last
    oops_constructor_overloaded_inputFromUser(String first, String middle, String last) {
        name = first + " " + middle + " " + last;
    }

    void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of name parts (1 / 2 / 3): ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (n == 1) {
            System.out.print("Enter First Name: ");
            String f = sc.nextLine();

            oops_constructor_overloaded_inputFromUser obj =
                    new oops_constructor_overloaded_inputFromUser(f);
            obj.display();

        } else if (n == 2) {
            System.out.print("Enter First Name: ");
            String f = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String l = sc.nextLine();

            oops_constructor_overloaded_inputFromUser obj =
                    new oops_constructor_overloaded_inputFromUser(f, l);
            obj.display();

        } else if (n == 3) {
            System.out.print("Enter First Name: ");
            String f = sc.nextLine();

            System.out.print("Enter Middle Name: ");
            String m = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String l = sc.nextLine();

            oops_constructor_overloaded_inputFromUser obj =
                    new oops_constructor_overloaded_inputFromUser(f, m, l);
            obj.display();

        } else {
            System.out.println("Invalid input!");
        }

        sc.close();
    }
}

