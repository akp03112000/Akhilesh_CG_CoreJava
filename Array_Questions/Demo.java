package Array_Questions;

public class Demo {
	public static void main(String[] args) {
		int[] arr;
		arr = new int[5];
		
		arr[0]=50;
		arr[1]=40;
		arr[2]=30;
		arr[3]=20;
		arr[4]=10;
		
		/* for loop...
		 * 
		 * for(int i =0; i<arr.length;i++) {
			System.out.println(arr[i]);
		}*/
		
		// for each loop 
		
		for(int x: arr) {
			System.out.println(x);
		}
		
		
		
	}

}
