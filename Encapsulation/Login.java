package Encapsulation;

public class Login {
	
	private String userName;
	private String password;
	
	Login(String userName,String password){
		this.userName=userName;
		//this.password=password;
		if(password.length()<=8) {
			System.out.println("must be greater than 8 character");
		}else {
			this.password=password;
		}
		
		
		
		
	}
	public String getUsername() {
		return userName;
	}
	public String getpassword() {
		return password;
	}
	
	void display() {
		System.out.println(getUsername());
		System.out.println(getpassword());
	}
	
	public static void main(String[] args) {
		Login l1 = new Login("akp","12345");
		
		l1.display();
	}

}
