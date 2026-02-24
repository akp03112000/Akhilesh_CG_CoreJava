
package Basic_of_java;
import java.util.Scanner;
class DivisisbleBy7
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter the number: ");
  int number =sc.nextInt();

  if(number%7==0){
      System.out.println("Divisible by 7");
  }else{
      System.out.println("Not Divisible by 7");
  }
}
}