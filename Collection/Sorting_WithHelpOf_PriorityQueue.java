package Collection;
import java.util.*;
import java.util.PriorityQueue;


public class Sorting_WithHelpOf_PriorityQueue {
	public static void main(String[] args) {
	
	int[] arr = {50,12,58,63,14};
	
	PriorityQueue<Integer> pq = new PriorityQueue<>();
	for(int x: arr) {
		pq.offer(x);
		
	}while(!pq.isEmpty()) {
	System.out.println(pq.poll()+"");

}
}
}