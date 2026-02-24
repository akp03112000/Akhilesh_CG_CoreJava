package Enum_Concept;
import java.util.Scanner;
public class Calculator_enum {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        double num1 = sc.nextDouble();

	        System.out.print("Enter second number: ");
	        double num2 = sc.nextDouble();

	        System.out.println("Choose operation: ADD, SUBTRACT, MULTIPLY, DIVIDE");
	        String input = sc.next().toUpperCase();

	        try {
	        	Enum_Calculator op = Enum_Calculator.valueOf(input);

	            switch (op) {
	                case ADD:
	                    System.out.println("Result = " + (num1 + num2));
	                    break;

	                case SUBTRACT:
	                    System.out.println("Result = " + (num1 - num2));
	                    break;

	                case MULTIPLY:
	                    System.out.println("Result = " + (num1 * num2));
	                    break;

	                case DIVIDE:
	                    if (num2 == 0) {
	                        System.out.println("Cannot divide by zero");
	                    } else {
	                        System.out.println("Result = " + (num1 / num2));
	                    }
	                    break;
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Invalid operation!");
	        }

	        sc.close();
	    
	}


}
