package Generics;

import java.util.*;
public class Student {
	public static void main(String[] args) {
		ArrayList<String> s1 = new ArrayList<> ();
		s1.add("Akhilesh");
		s1.add("Vikash");
		s1.add("Sanat");
		s1.add("Saumil");
		s1.add("Devesh");
		
		System.out.println(s1);
		
		System.out.println(s1.contains("Sanat"));
		
		System.out.println(s1.remove("Sanat"));
		
		System.out.println(s1);
		
	}

}
