package Enum_Concept;

import java.util.Scanner;

public class Main_Class_Enum_Demo {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a weekday:");
		String input = sc.next().toUpperCase(); // convert input to match enum

		try {
			Enum_Demo day = Enum_Demo.valueOf(input);

			switch (day) {
			case MONDAY:
			case TUESDAY:
			case WEDNESDAY:
			case THURSDAY:
			case FRIDAY:
				System.out.println("It's a Working Day");
				break;

			case SATURDAY:
			case SUNDAY:
				System.out.println("It's a Weekend");
				break;
			}

		} catch (IllegalArgumentException e) {
			System.out.println("Invalid weekday entered!");
		}

		sc.close();

	}

}
