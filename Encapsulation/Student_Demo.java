package Encapsulation;

public class Student_Demo {
	
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name=name;
	}
	
	public void setAge(int age) {
		this.age=age;
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	void display() {
		System.out.println(getName());
		System.out.println(getAge());
		
	}
	
	
	public static void main(String[] args) {
		Student_Demo s1 = new Student_Demo();
		
		s1.setName("Akhilesh");
		s1.setAge(25);
		
		s1.display();		
		
	}
	

}
