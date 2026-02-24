package this_Statement;

public class Employee {
	String name ;
	int id;
	
	Employee(String name, int id){
		this.name = name;
		this.id= id;
	}
	
	void display() {
		System.out.println(name);
		System.out.println(id);
	}
	public static void main(String[] args) {
		Employee e1 =new Employee("Akhil",123);
		Employee e2 = new Employee("Vikas",123456);
		
		e1.display();
		e2.display();
	}
	

}
