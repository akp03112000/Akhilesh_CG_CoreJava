package Exception;

public class MultipleCatch {
	public static void main(String[] args) {
		int a = 10;
		int b = 2;
		 int arr[] = {1,2,3,4,5,6};
		 try {
			 System.out.println(a/b);
			 System.out.println(arr[6]);
		 }catch(ArithmeticException e) {
			 System.out.println("Number cant be divide by zero");
			 
		 }catch(ArrayIndexOutOfBoundsException e){
			 System.out.println("Invalid Index");
			 
		 }finally {
			 System.out.println("Always executes");
		 }
	}

}
