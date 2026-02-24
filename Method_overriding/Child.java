package Method_overriding;

public class Child extends Parent{
	@Override
	void display() {
		System.out.println("Child class");
	
	
	System.out.println(super.sum(1,4));
	}
	
	public static void main(String[] args) {
		Child c= new Child();
		c.display();
	}

}
