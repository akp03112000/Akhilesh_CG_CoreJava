package MultiThreading;


	class User extends Thread {
		Synchronization acc;

	    User(Synchronization acc, String name) {
	        super(name);
	        this.acc = acc;
	    }

	    public void run() {
	        acc.withdraw(700);
	    
	}

}
