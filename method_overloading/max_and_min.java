package method_overloading;

import java.util.Scanner;
public class max_and_min {
	
	 // MAX methods
    static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    static int max(int a, int b, int c) {
        return max(max(a, b), c);
    }

    static int max(int a, int b, int c, int d) {
        return max(max(a, b, c), d);
    }

    static int max(int a, int b, int c, int d, int e) {
        return max(max(a, b, c, d), e);
    }

    // MIN methods
    static int min(int a, int b) {
        return (a < b) ? a : b;
    }

    static int min(int a, int b, int c) {
        return min(min(a, b), c);
    }

    static int min(int a, int b, int c, int d) {
        return min(min(a, b, c), d);
    }

    static int min(int a, int b, int c, int d, int e) {
        return min(min(a, b, c, d), e);
    }
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter the number1: ");
    	int n1 = sc.nextInt();
    	System.out.println("Enter the number2: ");
    	int n2 = sc.nextInt();
    	System.out.println("Enter the number3: ");
    	int n3 = sc.nextInt();
    	System.out.println("Enter the number4: ");
    	int n4 = sc.nextInt();
    	System.out.println("Enter the number5: ");
    	int n5 = sc.nextInt();
    	
    	int res= max(n1,n2,n3,n4,n5);
    	int res1= min(n1,n2,n3,n4,n5);
    	
    	System.out.println(res);
    	System.out.println(res1);
    	
    	
    
    }

}
