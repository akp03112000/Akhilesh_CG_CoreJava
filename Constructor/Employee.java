package Constructor;

public class Employee {
	int id;
	String name;
	
	Employee(int id1, String name1){
		id =id1;
		name = name1;
	}
	
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
	public static void main(String[] args) {
		Employee e1 = new Employee(5,"Akhilesh");
		
		e1.display();
	}

}
