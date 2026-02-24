package Constructor;

public class Car {
	String brand;
	int price;
	
	Car(String brand1, int price1){
		brand=brand1;
		price=price1;
		
	}
	
	Car(){
		brand = "Suzuki";
		price=500000;
		
	}
	
	void display() {
		System.out.println(brand);
		System.out.println(price);
	}
	
	public static void main(String[] args) {
		Car c1 = new Car();
		Car c2 = new Car("Mahindra",800000);
		
		c1.display();
		c2.display();
	}

}
