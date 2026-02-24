package Collection;
import java.util.*;
public class Map_Demo {
	public static void main(String[] args) {
		Map<Integer,String> m = new HashMap<Integer, String>();
		m.put(1, "Akhilesh");
		m.put(2, "Saumil");
		m.put(3, "Saumyadeep");
		m.put(4, "Devesh");
		m.put(5, "Akash");
		
		System.out.println(m);
		
		System.out.println(m.get(4));
		
		System.out.println(m.remove(5));
		
		System.out.println(m);
		
		System.out.println(m.size());
		m.put(null, null);
		m.put(null, null);
		System.out.println(m);
		m.put(5, null);
		m.put(null, "Vikas");
		System.out.println(m);
		//m.clear();
		System.out.println(m);
		m.put(3, "Saumya");
		System.out.println(m);
		
		/*int a =9;
		Integer b =a; // autoboxing;
		
		Integer c  =6;
		int  d = c; // auto unboxing...
		
		System.out.println(b+" "+d);*/
		
	}

}


