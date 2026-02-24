package Employee_Management_System;


public abstract class Employee {
	private int id;
	private String name;
	
	
	 public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}


	 public int getId() {
		return id;
	}


	public String getName() {
		return name;
	}


	 abstract void calculateSalary();
	 
	 void showDetails() {
		 System.out.println("Employee id: "+id);
		 System.out.println("Employee name: "+name);
	 }

}