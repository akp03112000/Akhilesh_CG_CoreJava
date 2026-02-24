
package Basic_of_java;

import java.util.Scanner;
class Result
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the marks: ");
  int marks =sc.nextInt();
  String res;

  if(marks>90 && marks<=100){
	res="Distinction";
}
  else if(marks > 85 && marks <= 95){
 	res="First";
}
  else if(marks > 60 && marks <= 85){
 	res="Second";
}
  else if(marks > 50 && marks <= 60){
 	res="Pass";
}
  else {
 	res="Fail";
}
  System.out.println("The given number is: " + res);
  
}
}