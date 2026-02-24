// WAP to read the detail of student and the number of student is user input....

package Basic_of_java;

import java.util.Scanner;
class StudentDetail
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the  number of student: ");
  int number =sc.nextInt();
 
  sc.nextLine();

  
  int i =1;

  do{
	System.out.println("Enter the name of student - ");
	String name = sc.nextLine();

	System.out.println("Enter the id of student");
	int id = sc.nextInt();

	System.out.println("Enter the mark of student");
	int mark = sc.nextInt();

	i++;

		System.out.println(name);
		System.out.println(id);
		System.out.println(mark);
  
	
     
    }

  while(i<=5);
	
}
}