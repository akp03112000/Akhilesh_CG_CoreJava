package Class_Object;

public class Book {
	String title;
	String author;
	
	void display() {
		System.out.println(title);
		System.out.println(author);
		}
	
	public static void main(String[] args) {
		Book b1 = new Book();
		b1.title = "Akhiles's book";
		b1.author = "Akhilesh";
		
		b1.display();
		
	}
}

