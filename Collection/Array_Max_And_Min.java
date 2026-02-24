package Collection;

import java.util.Vector;
import java.util.Collections;

public class Array_Max_And_Min {
	public static void main(String[] args) {
		Vector v1 = new Vector();
		v1.add(15);
		v1.add(18);
		v1.add(14);
		v1.add(13);
		v1.add(20);
		v1.add(24);
		
		System.out.println(v1);
		System.out.println("Minimum element is: "+Collections.min(v1));
		System.out.println("Maximum element is: "+Collections.max(v1));
		
	}

}
