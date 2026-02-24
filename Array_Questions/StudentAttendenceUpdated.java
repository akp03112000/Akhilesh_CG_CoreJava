package Array_Questions;


import java.util.Scanner;
public class StudentAttendenceUpdated {
	public static void main(String[] args) {

        String[] studentNames = {
            "Akhilesh", "Vikash", "Akash", "Devesh", "Saumil",
            "Shubhankar", "Priyanshu", "Yash", "Vaibhav", "Vivek"
        };

        int totalStudents = studentNames.length;
        boolean[] isPresent = new boolean[totalStudents];

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of present students: ");
        int presentCountInput = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < presentCountInput; i++) {
            System.out.print("Enter name of present student " + (i + 1) + ": ");
            String name = sc.nextLine();

            boolean found = false;

            for (int j = 0; j < totalStudents; j++) {
                if (name.equalsIgnoreCase(studentNames[j])) {
                    isPresent[j] = true;
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("⚠ Student not found: " + name);
            }
        }

        int present = 0;
        int absent = 0;

        System.out.println("\n--- Attendance Report ---");

        for (int i = 0; i < totalStudents; i++) {
            if (isPresent[i]) {
                present++;
                System.out.println(studentNames[i] + " : PRESENT");
            } else {
                absent++;
                System.out.println(studentNames[i] + " : ABSENT");
            }
        }

        System.out.println("\nTotal Present: " + present);
        System.out.println("Total Absent: " + absent);

        sc.close();
    }

}
