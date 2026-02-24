package this_Statement;

public class this_demo {
	String name;
	
	this_demo(String name){
		this.name = name;
	}
		
		void display() {
			System.out.println(name);
			
		}


	
	public static void main(String[] args) {
		this_demo d1 = new this_demo("Akhilesh");
		
		d1.display();
		
	}
}
