package Employee_Management_System;

public class Manager extends Employee {
	
	private int baseSalary;
	private int bonus;
	
	public Manager(int id,String name,int baseSalary, int bonus) {
		super(id,name);
		this.baseSalary = baseSalary;
		this.bonus = bonus;
	}
	
	void calculateSalary() {
		showDetails();
		System.out.println("Base Salary: "+baseSalary);
		System.out.println("Bonus: "+bonus);
		System.out.println("Total Salary: "+(baseSalary+bonus));
	}
	
	
	
}
