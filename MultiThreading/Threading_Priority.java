package MultiThreading;

public class Threading_Priority extends Thread{
	

	    public Threading_Priority(String name, int priority) {
	        setName(name);
	        setPriority(priority);
	    }

	    @Override
	    public void run() {
	        System.out.println(
	            "Running Thread: " + getName() +
	            " | Priority: " + getPriority()
	        );

	        for (int i = 1; i <= 3; i++) {
	            System.out.println(getName() + " - Task " + i);
	        }

	        System.out.println(getName() + " finished\n");
	    
	}



	    public static void main(String[] args) throws InterruptedException {

	    	Threading_Priority t1 = new Threading_Priority("Thread-1", 1);
	    	Threading_Priority t2 = new Threading_Priority("Thread-2", 2);
	    	Threading_Priority t3 = new Threading_Priority("Thread-3", 3);
	    	Threading_Priority t4 = new Threading_Priority("Thread-4", 4);
	    	Threading_Priority t5 = new Threading_Priority("Thread-5", 5);

	        // Start and wait for each thread (one at a time)
	        t1.start();
	        t1.join();

	        t2.start();
	        t2.join();

	        t3.start();
	        t3.join();

	        t4.start();
	        t4.join();

	        t5.start();
	        t5.join();

	        System.out.println("All threads completed execution");
	    
	}


}
