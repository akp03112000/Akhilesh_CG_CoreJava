package Class_Object;

public class Laptop {
	
	String brand;
	int ram;
	
	
	void showdetails() {
		System.out.println(brand);
		System.out.println(ram);
	}
	
	public static void main(String[] args) {
		Laptop l1 = new Laptop();
		Laptop l2 = new Laptop();
		Laptop l3 = new Laptop();
		l1.brand= "Asus";
		l1.ram=8;
		
		l2.brand= "Vivo";
		l2.ram=4;
		
		l3.brand= "Acer";
		l3.ram=16;
		
		l1.showdetails();
		
		l2.showdetails();
		
		l3.showdetails();
	}

}
