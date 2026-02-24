package inheritance_Is_Relationship;

public class Person {
	String name;
	int age;
	
	Person(String name, int age){
		this.name =name;
		this.age=age;
		
	}
	void display() {
		System.out.println(name);
		System.out.println(age);
	}
	public static void main(String[] args) {
		Person p = new Person("Akhil",26);
		p.display();
	}

}
