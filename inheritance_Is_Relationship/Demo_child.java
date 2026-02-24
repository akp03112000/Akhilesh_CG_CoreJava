package inheritance_Is_Relationship;

public class Demo_child extends Demo_parent{
	void read() {
		System.out.println("child alss");
	}
	public static void main(String[] args) {
		Demo_child a = new Demo_child();
		a.read();
		a.eat();
	}

}
