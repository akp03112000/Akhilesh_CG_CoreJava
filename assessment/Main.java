package assessment;

import java.util.Scanner;
public class Main {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ----- NAME INPUT -----
        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Middle Name (press Enter if none): ");
        String middle = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        Name n = new Name(first, middle, last);
        n.displayName();

        // ----- PASSWORD INPUT -----
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        Password p = new Password(pwd);

        sc.close();
    }

}
