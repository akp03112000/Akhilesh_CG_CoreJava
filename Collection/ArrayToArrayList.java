package Collection;
import java.util.*;

public class ArrayToArrayList {
	
	public static void main(String[] args) {
		int a[] = {1,2,3,4,5};
		ArrayList a1 = new ArrayList();
		
		for(int i =0;i<a.length;i++) {
			a1.add(a[i]);
		}
		System.out.println(a1);
		
		
	}

}
