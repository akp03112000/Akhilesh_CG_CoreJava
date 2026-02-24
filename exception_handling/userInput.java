package exception_handling;

import java.util.Scanner;

public class userInput {
	
	public static void main(String[] args) {
		/*int a, b;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numerator: ");
		a = sc.nextInt();
		System.out.println("Enter the denominator: ");
		b = sc.nextInt();*/
		int[] arr = {1,2,3,4,5};
		int n = arr.length;
		
		
		
		try {
			/*int res = a/b;
			System.out.println(res);*/
			for(int i =0; i<=n+2;i++) {
				System.out.println(arr[i]);
			}
			 
		}catch(ArithmeticException e) {
			System.out.println("Exception handled");
			
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array exception handled");
		
		
	}
	}

}
