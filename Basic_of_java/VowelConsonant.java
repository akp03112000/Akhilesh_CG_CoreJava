// WAP to check given character is vowel or consonant;;;;;

package Basic_of_java;
import java.util.Scanner;
class VowelConsonant
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter character: ");
  char a=sc.next().charAt(0);
  
  
  if(a == 'a' || a == 'e'|| a == 'i'|| a =='o' || a =='u' || a =='A' || a == 'E' || a ==  'I'|| a == 'O' || a == 'U'){
	System.out.println(a + " It is Vowel");
  }else{
	System.out.println(a + " It is Consonant");

  
     }

        
  }
}