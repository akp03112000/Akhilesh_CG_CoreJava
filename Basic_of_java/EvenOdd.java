// check the given number is even or odd ...

package Basic_of_java;
import java.util.Scanner;
class EvenOdd
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter Nmuber: ");
  int number = sc.nextInt();
  String result = number%2 ==0 ? "THE GIVEN NUMBER IS EVEN NUMBER" : "THE GIVEN NUMBER IS ODD NUMBER";
  
  

  


                               
                         

        
  System.out.println(result);
}
}