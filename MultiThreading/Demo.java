package MultiThreading;

public class Demo extends Thread{
	
	@Override
	    public void run() {
	        System.out.println("Thread running: " + Thread.currentThread().getName());
	    }

	    public static void main(String[] args) {
	        Demo t1 = new Demo();
	        t1.start(); 
	        //t1.start();// starts a new thread
	    
	}


}
