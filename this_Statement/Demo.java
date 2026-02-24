package this_Statement;

public class Demo {
	
	String name;
	
	Demo(String name){
		this.name = name;
	}
	
	void display() {
		System.out.println(name);
	}
	
	void show() {
		this.display();
	}
	
	public static void main(String[] args) {
		Demo d1 = new Demo("Vikas");
		
		d1.show();
	}

}
