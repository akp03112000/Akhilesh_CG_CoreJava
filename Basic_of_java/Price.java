package Basic_of_java;


import java.util.Scanner;
class Price
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);

  System.out.println("Enter product name along with price: ");
  System.out.println("Enter first product name: ");
  String ProductName1 =sc.next();
  System.out.println("Enter first product  price: ");
  int FirstProductprice =sc.nextInt();

  System.out.println("Enter second product name: ");
  String ProductName2 =sc.next();
  System.out.println("Enter second product  price: ");
  int SecondProductprice =sc.nextInt();

  System.out.println("Enter third product name: ");
  String ProductName3 =sc.next();
  System.out.println("Enter third product  price: ");
  int ThirdProductprice =sc.nextInt();

  int Total = FirstProductprice + SecondProductprice + ThirdProductprice;

  if(Total>=10000){
                  System.out.println("Congratulation you are eligible for 20% discount");
                  double discount  = Total *0.20;
                  double finalPrice = Total - discount;
                  System.out.println("Total product price is "+ Total +"and 20% discount "+ discount +"and final price is: " +finalPrice);
                  }
}
}
 
                  
                 




  

  
  

  


                               
                         

