package Object_class;

public class Bag {
	String brand;
	String color;
	int price;
	
	Bag(String brand, String color, int price){
		this.brand = brand;
		this.color=color;
		this.price=price;
	}
	@Override
	public boolean equals(Object obj) {
		Bag b = (Bag)obj;
		return 	this.brand == b.brand && this.color ==b.brand && this.price == b.price;	
	}
	
	public static void main(String[] args) {
		Bag b1= new Bag("Zara","Red",5000);
		Bag b2= new Bag("Zara","Red",5000);
		System.out.println(b1.equals(b2));
	}

}