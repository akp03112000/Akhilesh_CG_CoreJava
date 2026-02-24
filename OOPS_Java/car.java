package OOPS_Java;

public class car {
	
		String Name;
		String Brand;
		String Color;
		int Price;
		
		
		// non parameterized constructor
		//car(){
		//	System.out.println("Constructor called");
		//}
		
		// parameterized constructor
		
		car(String Name, String Brand, int Price){
			System.out.println("Parametrized constructor called!!!");
			this.Name =Name;
			this.Brand = Brand;
			this.Price = Price;
		}
		
		// copy constructor
		
		
		
		
		
		public  void printinfo() {
			System.out.println(this.Name);
		     
			System.out.println(this.Brand);
			
			System.out.println(this.Price);
		
		}
		
		
		public static void main (String[] args) {
			// here default constructor is working...
			car c1 = new car("Baleno","Suzuki",500000);
			
			car c2 = new car("Scorpio","Mahindra",2500000);
			
			car c3 = new car("Virtus","Volswagen",2000000);
			
			
			//c1.Name = "Baleno";
			//c1.Brand = "Suzuki";
			//c1.Price = 500000;
			
			
			System.out.println("----Car info----");
			/*System.out.println(c1.Name);
			System.out.println(c1.Brand);
			System.out.println(c1.Price);
			
			System.out.println(c2.Name);
			System.out.println(c2.Brand);
			System.out.println(c2.Price);
			
			System.out.println(c3.Name);
			System.out.println(c3.Brand);
			System.out.println(c3.Price);*/
			
			c1.printinfo();
			c2.printinfo();
			c3.printinfo();
			
			
		}

}
