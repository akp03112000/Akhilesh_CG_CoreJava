package Class_Object;

public class ATM {
	int pin;
	
	
	void validatePin(int inputPin){
		if(pin==inputPin) {
			System.out.println("Access Granted");
		}
		else {
			System.out.println("Access denied");
		}
		
	}
	public static void main(String[] args) {
		ATM a1=new ATM();
		a1.pin=1234;
		
		a1.validatePin(1234);
		
		
	}

}
