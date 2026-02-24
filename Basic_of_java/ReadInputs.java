package Basic_of_java;


import java.util.Scanner;
class ReadInputs
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);
  System.out.println("Enter your first name: ");
  String FirstName=sc.next();
  System.out.println("Enter your last name: ");
  String LastName=sc.next();
  System.out.println("Enter your college name: ");
  String CollegeName=sc.next();
  System.out.println("Enter your Registration Number: ");
  int RegistrationNumber=sc.nextInt();
  System.out.println(FirstName);
  System.out.println(LastName);
  System.out.println(CollegeName);
  System.out.println(RegistrationNumber);
  
}
}
  
  

