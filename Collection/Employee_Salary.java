package Collection;
import java.util.ArrayList;
public class Employee_Salary {
	

	
	    int id;
	    String name;
	    double salary;
	    String role;

	    Employee_Salary(int id, String name, double salary, String role) {
	        this.id = id;
	        this.name = name;
	        this.salary = salary;
	        this.role = role;
	    }

	    void display() {
	        System.out.println(id + " " + name + " " + salary + " " + role);
	    }
	


	    public static void main(String[] args) {

	        ArrayList<Employee_Salary> list = new ArrayList<>();

	       
	        list.add(new Employee_Salary(101, "Akhilesh", 30000, "Developer"));
	        list.add(new Employee_Salary(102, "Aman", 28000, "Tester"));
	        list.add(new Employee_Salary(103, "Rahul", 35000, "Manager"));

	        System.out.println("Before salary update:");
	        for (Employee_Salary e : list) {
	            e.display();
	        }

	        
	        Employee_Salary emp = list.get(1);  // Aman
	        emp.salary = 32000;

	        list.set(1, emp); // set updated object

	        System.out.println("\nAfter salary update:");
	        for (Employee_Salary e : list) {
	            e.display();
	        }
	    }
	}



