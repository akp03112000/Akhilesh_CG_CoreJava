package MultiThreading;

	public class DeadlockDemo {

	    static final Object Lock1 = new Object();
	    static final Object Lock2 = new Object();

	    static class Thread1 extends Thread {
	        public void run() {
	            synchronized (Lock1) {
	                System.out.println("Thread-1: Holding Lock1");

	                try { Thread.sleep(100); } catch (Exception e) {}

	                synchronized (Lock2) {
	                    System.out.println("Thread-1: Holding Lock1 & Lock2");
	                }
	            }
	        }
	    }

	    static class Thread2 extends Thread {
	        public void run() {
	            synchronized (Lock2) {
	                System.out.println("Thread-2: Holding Lock2");

	                try { Thread.sleep(100); } catch (Exception e) {}

	                synchronized (Lock1) {
	                    System.out.println("Thread-2: Holding Lock2 & Lock1");
	                }
	            }
	        }
	    }

	    public static void main(String[] args) {
	        new Thread1().start();
	        new Thread2().start();
	    
	}


}
