package Class_Object;

public class Car {
	
	String brand;
	String color;
	
	void showdetails() {
		System.out.println(brand);
		System.out.println(color);
		
	}
	
	public static void main(String[] args) {
		Car c1 = new Car();
		c1.brand = "Suzuki";
		c1.color="Red";
		
		c1.showdetails();
	}

}
