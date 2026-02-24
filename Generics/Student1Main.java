package Generics;
import java.util.*;

public class Student1Main {
	
	public static void main(String[] args) {
		ArrayList<Student1> a1 = new ArrayList<> ();
		a1.add(new Student1 ("Akhilesh",101,58));
		a1.add(new Student1 ("Akash",102,45));
		a1.add(new Student1 ("Vikash",103,20));
		a1.add(new Student1 ("Saumil",104,59));
		a1.add(new Student1 ("Shubhankar",105,48));
		
		System.out.println(a1);
		for(int i =0; i<a1.size();i++) {
			System.out.println(a1.get(i).name);
			if(a1.get(i).name.equals("Saumil")) {
				a1.remove(i);
				break;
			}
		}
		System.out.println(a1);
		
	}

}
