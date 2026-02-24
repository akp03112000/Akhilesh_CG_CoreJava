// WAP 1) Welcome message
// 2) CHoose one veg or non veg
// 3) menu having price
// 4) 

package Basic_of_java;

import java.util.Scanner;
class FoodMenu
{
  public static void main(String[] args)
 {
  Scanner sc =new Scanner(System.in);
 
  
  System.out.println("WELCOME TO OUR RESTURANT!!");
  System.out.print("Enter choice for VEG menu go for 1 and for NON-VEG menu go for 2: ");
  int choice = sc.nextInt();
  if(choice == 1){
 	System.out.println("______VEG MENU!!______");
	
	System.out.println("Mix veg           100/plate");
	System.out.println("Rajma             150/plate");
	System.out.println("Tandoori Roti     100/plate");
	System.out.println("Dal fry           180/plate");
	System.out.println("Matar Paneer      90/plate");
	
	}else{
		System.out.println("______NON-VEG MENU!!______");
	
	System.out.println("Chicken masala           100/plate");
	System.out.println("Egg fry                  150/plate");
	System.out.println("Biryani                  100/plate");
	System.out.println("Mutton                   180/plate");
	System.out.println("Fish fry                 90/plate");
	}
	
  
    

  
}
}