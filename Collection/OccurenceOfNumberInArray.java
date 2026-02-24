package Collection;
import java.util.*;

public class OccurenceOfNumberInArray {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 2, 1, 4, 2, 3};

		Map<Integer, Integer> map = new HashMap<>();

		for (int num : arr) {
		    if (map.containsKey(num)) {
		        map.put(num, map.get(num) + 1);
		    } else {
		        map.put(num, 1);
		    }
		}
		    System.out.println("Number Frequency:");
	        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
	            System.out.println(e.getKey() + " -> " + e.getValue());
		}

	}


}