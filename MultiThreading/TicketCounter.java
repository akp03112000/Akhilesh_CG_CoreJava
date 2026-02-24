package MultiThreading;

public class TicketCounter {


	    int tickets = 10;   // shared resource

	    // synchronized method
	    synchronized void sellTicket(String counterName) {

	        if (tickets > 0) {
	            System.out.println(counterName + " sold ticket no: " + tickets);
	            tickets--;

	            try {
	                Thread.sleep(500); // simulate delay
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        } else {
	            System.out.println(counterName + " : No tickets available");
	        
	    }
	}

	


	    public static void main(String[] args) {

	        TicketCounter tc = new TicketCounter();

	        Counter c1 = new Counter(tc, "Counter-1");
	        Counter c2 = new Counter(tc, "Counter-2");

	        c1.start();
	        c2.start();
	    }
	}



