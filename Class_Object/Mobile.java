package Class_Object;

public class Mobile {
	
	String brand;
	int price;
	
	void show() {
		System.out.println(brand);
		System.out.println(price);
		
	}
	public static void main(String[] args) {
		Mobile m1 = new Mobile();
		Mobile m2 = new Mobile();
		m1.brand="Nokia";
		m1.price=5000;
		m2.brand="Samsung";
		m2.price=8000;
		
		m2.show();
	}

}
