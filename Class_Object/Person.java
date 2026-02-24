package Class_Object;

public class Person {
	
	String name;
	int age;
	
	void isEligibleToVote() {
		if(age>=18) {
			System.out.println("Eligible");
		}else {
			System.out.println("Non eligible");
		}
	}
	public static void main(String[] args) {
		Person p1 = new Person();
		p1.name = "Akhilesh";
		p1.age = 25;
		
		p1.isEligibleToVote();
	}

}
