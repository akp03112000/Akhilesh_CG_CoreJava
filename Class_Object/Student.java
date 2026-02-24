package Class_Object;

public class Student {
	
	String name;
	int marks;
	
	void checkResult() {
		if(marks>=40) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.name= "Akhil";
		s1.marks=50;
		
		s1.checkResult();
	}

}
