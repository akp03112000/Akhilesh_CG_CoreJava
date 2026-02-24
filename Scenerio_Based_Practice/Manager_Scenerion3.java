package Scenerio_Based_Practice;

public class Manager_Scenerion3 extends Scenerio3{
	
	int BonusSalary;
	
	Manager_Scenerion3(int BonusSalary, int Basesalary ){
		super(Basesalary);
		this.BonusSalary=BonusSalary;
	}
	
	void display() {
		System.out.println("Employee Salary: "+ Basesalary);
		System.out.println("Manager Bonus: "+ BonusSalary);
		System.out.println("Total Salary: "+(Basesalary+BonusSalary));
	}
	
	public static void main(String[] args) {
		Manager_Scenerion3 m= new Manager_Scenerion3(10000,50000);
		
		m.display();
	}

}
