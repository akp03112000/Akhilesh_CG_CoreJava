package ComparatorAndComparable;

public class Comparator_DEmo_Employee{
	
	    int employeeId;
	    String name;
	    int age;
	    int experience;
	    double salary;
	    String role;

	    Comparator_DEmo_Employee(int employeeId, String name, int age, int experience, double salary, String role) {
	        this.employeeId = employeeId;
	        this.name = name;
	        this.age = age;
	        this.experience = experience;
	        this.salary = salary;
	        this.role = role;
	    }

	    @Override
	    public String toString() {
	        return employeeId + " | " + name + " | " + age + " | " +
	               experience + " | " + salary + " | " + role;
	    
	}


}
