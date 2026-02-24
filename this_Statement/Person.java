package this_Statement;

public class Person {
	
	String name;
	int age;
	int salary;
	
	Person(String name){
		this.name=name;
		
	}
	
	Person(String name, int age){
		this(name);
		this.age=age;
		
	}
	
	Person(String name, int age, int salary){
		this(name,age);
		
		this.salary = salary;
	}
	
	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(salary);
	}
	
	public static void main(String[] args) {
		Person p1 = new Person("Akhil",123);
		Person p2 = new Person("Akhil");
		Person p3 = new Person("Vikas",1234,500000);
		
		
		p1.display();
		p2.display();
		p3.display();
	}

}
