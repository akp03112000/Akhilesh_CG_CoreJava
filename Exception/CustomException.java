package Exception;
import java.util.*;

public class CustomException extends Exception {
	CustomException(String message){
		super(message);
	}
	
	public static void AgeCheck(int age) throws CustomException {
		if(age<18) {
			throw new CustomException("Age is less than 18");
		}else {
			System.out.println("eligilble to vote");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age: ");
		
		try{
			int age = sc.nextInt();
			AgeCheck(age);
		}catch(CustomException e) {
			System.out.println(e.getMessage());
			
		}
		
		
		
		
	}

}
