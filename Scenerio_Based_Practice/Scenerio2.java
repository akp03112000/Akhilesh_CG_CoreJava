package Scenerio_Based_Practice;

public class Scenerio2 {
	int AccountNumber;
	private int balance;
	
	
	public void getbalance() {
		if(balance<0) {
			System.out.println("Invalid balance");
			System.out.println("Balance: 0");
		}else {
		System.out.println("Balance: "+balance);
		}
	}
	
	Scenerio2(int AccountNumber, int balance){
		this.AccountNumber=AccountNumber;
		this.balance=balance;
	}
	
	void display() {
		System.out.println("Account Number : "+ AccountNumber);
		getbalance();
	}
	public static void main(String[] args) {
		Scenerio2 s = new Scenerio2(12419868,5000);
		s.display();
	}

}
