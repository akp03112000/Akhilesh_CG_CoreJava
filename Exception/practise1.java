package Exception;

public class practise1 {
	public static void main(String[] args) {
		
		
		try {
			int a =100;
			int b=0;
			System.out.println(a/b);
		}
			catch(ArithmeticException e) {
				System.out.println("Invalid division");
			}
		
		
	}
}


