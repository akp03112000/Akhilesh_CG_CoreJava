package Inheritence;

public class B extends A{
	
	B(){
		System.out.println(" B default constructor");
		
	}
	
	B(int a){
		
	}
	public static void main(String[] args) {
		B objA = new  B();
		B objB = new B(10);
	
		
	}

}
