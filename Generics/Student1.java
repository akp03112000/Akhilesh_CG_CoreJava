package Generics;

public class Student1 {
	String name;
	int id;
	int marks;
	public Student1(String name, int id, int marks) {
		this.name =name;
		this.id=id;
		this.marks=marks;
	}
		@Override
		public String toString() {
			return "Name: "+name+" Id: "+id+" Marks: "+marks;
			
		}
		
	}


