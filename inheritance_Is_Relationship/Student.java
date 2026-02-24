package inheritance_Is_Relationship;

public class Student extends Person{
	int rollNu;
	
	Student(int rollNu, String name, int age){
		super(name, age);
		this.rollNu=rollNu;
	}
	void display() {
		super.display();
		System.out.println(rollNu);
		
	}
	
	public static void main(String[] args) {
		Student s = new Student(45,"Akhil",26);
		
		s.display();
		
	}
	

}
