package this_Statement;

public class Student {
	
	String name;
	int id;
	
	Student(){
		this("akhil",123);
	}
	Student(String name, int id){
		this.name= name;
		this.id = id;
		
		
	}
	void display() {
		System.out.println(name);
		System.out.println(id);
	}
	
	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student("Vikas",123);
		
		
		s1.display();
		s2.display();
		
		
	}

}
