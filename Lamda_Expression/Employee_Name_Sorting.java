package Lamda_Expression;
import java.util.*;
public class Employee_Name_Sorting {



	    int id;
	    String name;
	    double salary;

	    Employee_Name_Sorting(int id, String name, double salary) {
	        this.id = id;
	        this.name = name;
	        this.salary = salary;
	    }

	    @Override
	    public String toString() {
	        return id + " " + name + " " + salary;
	    }
	

	    public static void main(String[] args) {

	        List<Employee_Name_Sorting> employees = new ArrayList<>();
	        employees.add(new Employee_Name_Sorting(3, "Charlie", 50000));
	        employees.add(new Employee_Name_Sorting(1, "Alice", 60000));
	        employees.add(new Employee_Name_Sorting(2, "Bob", 55000));

	        // Sort by employee name
	        employees.stream()
	                 .sorted(Comparator.comparing(emp -> emp.name))
	                 .forEach(System.out::println);
	    
	}


}
