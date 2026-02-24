package Employee_Management_System;

public class Developer extends Employee {
	private int salary;
	
	public Developer(int id, String name,int salary) {
		super(id,name);
		this.salary=salary;
		
	}
	@Override
	void calculateSalary() {
		showDetails();
		System.out.println("Salary: "+salary);
	}

}
