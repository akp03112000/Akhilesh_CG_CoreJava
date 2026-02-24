package MultiThreading;

public class RunnableDemo implements Runnable {
	
	    public void run() {
	        System.out.println("Thread running: " + Thread.currentThread().getName());
	    }

	    public static void main(String[] args) {
	        Thread t1 = new Thread(new RunnableDemo());
	        t1.start();
	    
	}


}
