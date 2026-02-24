package Exception;

public class Demo {
	public static void main(String[] args) {
		
	
	/*
	int res=a/b;
	System.out.println(res);*/
		try {

			int a = 10;
			int b=0;
			System.out.println(a/b);
		}catch(ArithmeticException e){
			System.out.println("Cannot divide by zero");
		}finally {
			System.out.println("It can be divide manually");
		}
		
	}

}
