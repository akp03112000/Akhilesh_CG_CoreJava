package Class_Object;

public class BankAccount {
	
	int accountNumber;
	int balance;
	
	void deposit(int amount) {
		balance= balance +amount;
	}
	
	void displaybalance(){
		System.out.println("Balance is : "+ balance);
	}
	public static void main(String[] args) {
	
	BankAccount b1 = new BankAccount();
	b1.accountNumber = 123456;
	b1.balance = 5000;
	
	b1.deposit(10000);
	b1.displaybalance();
	

}
}
