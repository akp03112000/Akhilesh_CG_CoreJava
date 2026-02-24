package MultiThreading;


	class Counter extends Thread {

	    TicketCounter ticketCounter;

	    Counter(TicketCounter ticketCounter, String name) {
	        super(name);
	        this.ticketCounter = ticketCounter;
	    }

	    public void run() {
	        while (true) {
	            ticketCounter.sellTicket(Thread.currentThread().getName());

	            if (ticketCounter.tickets <= 0)
	                break;
	        }
	    }
	

}
