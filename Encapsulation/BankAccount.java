package Encapsulation;

public class BankAccount {
	
	private int accountNumber;
	private int balance;
	
	BankAccount(int accountNumber, int balance){
		this.accountNumber=accountNumber;
		this.balance=balance;
		
	}
	
	public int getAccountNumber() {
		return accountNumber;
	}
	
	public int getBalance() {
		return balance;
	}
	
	void display() {
		System.out.println(getAccountNumber());
		System.out.println(getBalance());
	}
	
	public static void main(String[] args) {
		BankAccount b1 = new BankAccount(12345,5000);
		
		b1.display();
	}
	
	

}
