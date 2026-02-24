package Scenerio_Based_Practice;

public class Scenerio1 {
	String name;
	int age;
	
	Scenerio1(String name, int age){
		this.name=name;
		this.age=age;
		
	}
	void display() {
		System.out.println("Student Name: "+name);
		System.out.println("Student Age: "+age);
	}
	
	public static void main(String[] args) {
		Scenerio1 s1 =new Scenerio1("Akhil",26);
		
		s1.display();
	}

}
