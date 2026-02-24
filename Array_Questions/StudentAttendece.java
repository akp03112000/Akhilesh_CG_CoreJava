package Array_Questions;

import java.util.Scanner;

public class StudentAttendece {
    public static void main(String[] args) {

        int NumOfStudent = 10;
        String[] StudentNames = {
            "Akhilesh", "Vikash", "Akash", "Devesh", "Saumil",
            "Shubhankar", "Priyanshu", "Yash", "Vaibhav", "Vivek"
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of Student: ");
        String name = sc.next();

        int NumOfPresentStudent = 0;
        int NumOfAbsentStudent = 0;

        boolean found = false;

        for (int i = 0; i < NumOfStudent; i++) {
            if (name.equals(StudentNames[i])) {
                found = true;
                break;
            }
        }

        if (found) {
            NumOfPresentStudent = 1;
            NumOfAbsentStudent = NumOfStudent - 1;
            System.out.println(name + " is PRESENT");
        } else {
            NumOfPresentStudent = 0;
            NumOfAbsentStudent = NumOfStudent;
            System.out.println(name + " is ABSENT");
        }

        System.out.println("Present Students: " + NumOfPresentStudent);
        System.out.println("Absent Students: " + NumOfAbsentStudent);
    }
}

