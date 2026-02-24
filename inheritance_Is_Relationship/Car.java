package inheritance_Is_Relationship;

public class Car extends Vehicle{
	void drive() {
		System.out.println("Driving");
	}
	
	public static void main(String[] args) {
		Car c =new Car();
		c.start();
		c.drive();
	}

}
