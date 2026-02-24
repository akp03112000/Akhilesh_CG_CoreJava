package OOPS_Java;


import java.util.Scanner;

public class Login_page_getter_setter {
	
	private String username = "akhil";
	private int password = 0311;
	
	
	
	public int getPassword() {
		return this.password;
	}
	public void setPassword(int password) {
		this.password = password; 
	}
	
	public String getUsername() {
		return this.username;
	}
	public void setUsername(String username) {
		this.username = username; 
	}
	

	public static void main(String[] args) {
		
		System.out.println("Welcome to Login website\n");
		
		Scanner sc = new Scanner(System.in);
		int count = 3;
		
		boolean flag = false;
		
		Login_page_getter_setter p1 = new Login_page_getter_setter();
		
		for(int i=0;i<count;i++) {
			System.out.println("Plese enter your username:- ");
			String username = sc.nextLine();
			
			System.out.println("\n");
			
			System.out.println("Plese enter your password:- ");
			int password = sc.nextInt();
			
			sc.nextLine();
			
			if(p1.getPassword()!=password && !(username.equals(p1.getUsername()))) {
				System.out.println("Your have enter worng username or password");
				System.out.println((count-i-1) + " tries left");
			}else {
				flag = true;
				break;
			}
		}
		
		if(!flag) {
			
			System.out.println("Your are Blocked!!!!!\n");
			System.out.println("Do you forgot username or password");
			String responsePasswordChange = sc.nextLine();
			
			if(responsePasswordChange.equalsIgnoreCase("yes")) {
				System.out.println("username or password:- ");
				String typeChange = sc.nextLine();
				
				if(typeChange.equalsIgnoreCase("password"))
				{
					System.out.println("Enter new Password :- ");
					int newPassword = sc.nextInt();
					sc.nextLine();
					p1.setPassword(newPassword);
				
					System.out.println("Your password has been changed");
					System.out.println("Thanku for login!!");
					
					System.out.println("Changed Password is : - " + p1.getPassword());
				}
				else
				{
					System.out.println("Enter new Username :- ");
					String newUsername = sc.nextLine();
					p1.setUsername(newUsername);
				
					System.out.println("Your username has been changed");
					System.out.println("Thanku for login!!");
					
					System.out.println("Changed Username is : - " + p1.getUsername());
				}	
			}
		}else {
			System.out.println("Thanku for login!!");
			System.out.println("Now you can explore!!!!");
		}
	}

}