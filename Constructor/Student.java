package Constructor;

public class Student {
	String name;
	int marks;
	
	Student(String name1, int marks1){
		name = name1;
		marks=marks1;
		
	}
	Student(String name1){
		name=name1;
		
	}
	
	void display() {
		System.out.println(name);
		System.out.println(marks);
		
	}

	public static void main(String[] args) {
		Student s1 =new Student("Akhil");
		Student s2 = new Student("Akash", 95);
	
	s1.display();
	s2.display();

}
}
