// if the sides of triangle forms valid triangle check it is equilateral scalene or isoscales....

package phase1_level_2;

import java.util.Scanner;
public class problem_2 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		
		 System.out.println("Enter the 1st sides: ");
		 int side1 = sc.nextInt();
		 System.out.println("Enter the 2nd sides: ");
		 int side2 = sc.nextInt();
		 System.out.println("Enter the 3rd sides: ");
		 int side3 = sc.nextInt();
		 
		 //System.out.println((side1 +side2 >side3 && side2 +side3 >side3  && side1 +side3 >side2)? "Valid Triangle" :"Invalid Triangle");
		 
		 if(side1 +side2 >side3 && side2 +side3 >side3  && side1 +side3 >side2) {
			 System.out.println("Valid Triangle");
			 if(side1 == side2 && side3 == side2 &&  side1 == side3) {
				 System.out.println("Equilateral Triangle");
			 }
			 else if((side1 == side2 && side3 ==side2 &&  side1 !=side3) || (side1 == side2 && side3 !=side2 &&  side1 ==side3) || (side1 != side2 && side3 ==side2 &&  side1 ==side3)) {
				 System.out.println("Isosceles Trianle");
			 }
			 else {
				 System.out.println("Scalene Triangle");
			 }
		 }
		 else {
			 System.out.println("Invalid Triangle");
		 }
			
		
	}

}
