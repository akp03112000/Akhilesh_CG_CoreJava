package this_Statement;

public class Car {
	
	String model;
	int price;
	
	Car(String model, int price){
		this.model = model;
		this.price =price;
		
	}
	
	void display() {
		System.out.println(model);
		System.out.println(price);
	}
	
	public static void main(String[] args) {
		Car c1 = new Car("Wagnor",500000);
		
		c1.display();
	}

}
