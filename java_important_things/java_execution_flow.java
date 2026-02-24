package java_important_things;

public class java_execution_flow {
	
	


	    // 1️⃣ Static variable
	    static int a = printStaticVar();

	    // 2️⃣ Static block
	    static {
	        System.out.println("Static Block");
	    }

	    // 4️⃣ Non-static variable
	    int b = printNonStaticVar();

	    // 5️⃣ Non-static block
	    {
	        System.out.println("Non-static Block");
	    }

	    // 6️⃣ Constructor
	    java_execution_flow() {
	        System.out.println("Constructor");
	    }

	    // 7️⃣ Instance method
	    void show() {
	        System.out.println("Instance Method");
	    }

	    static int printStaticVar() {
	        System.out.println("Static Variable Initialized");
	        return 10;
	    }

	    int printNonStaticVar() {
	        System.out.println("Non-static Variable Initialized");
	        return 20;
	    }

	    // 3️⃣ main method
	    public static void main(String[] args) {
	        System.out.println("Main Method Start");

	        java_execution_flow obj = new java_execution_flow(); // object creation

	        obj.show();
	    }
	}


/*
 * Exact Order Java Follows

1️⃣ Static variables
2️⃣ Static block
3️⃣ main() method
4️⃣ Non-static variables
5️⃣ Non-static block
6️⃣ Constructor
7️⃣ Non-static (instance) methods




One-Page Flow Diagram (Memory Trick)

Class Load
   ↓
Static Variable
   ↓
Static Block
   ↓
main()
   ↓
Object Creation
   ↓
Non-static Variable
   ↓
Non-static Block
   ↓
Constructor
   ↓
Instance Method
*/ 

