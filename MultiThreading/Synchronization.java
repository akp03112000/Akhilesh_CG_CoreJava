package MultiThreading;

public class Synchronization {

	    int balance = 1000;

	    synchronized void withdraw(int amount) {
	        if (balance >= amount) {
	            System.out.println(Thread.currentThread().getName() + " withdrawing...");
	            balance -= amount;
	            System.out.println("Remaining Balance: " + balance);
	        } else {
	            System.out.println("Insufficient Balance");
	        }
	    }

	    public static void main(String[] args) {
	    	Synchronization acc = new Synchronization();

	        User u1 = new User(acc, "User-1");
	        User u2 = new User(acc, "User-2");

	        u1.start();
	        u2.start();
	    
	}


}
