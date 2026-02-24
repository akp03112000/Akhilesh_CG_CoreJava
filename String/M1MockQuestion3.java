package String;

/*
Practice Question 3 — Password Generation
m1 strings questions

Problem::::
You must generate a password from a username.
The password format is:

TECH_<ascii_sum><last2digits>

Rules
Username validation

The username must satisfy all conditions:

Length must be exactly 8
First 4 characters must be uppercase letters
Last 3 characters must be digits
Characters 5–6 must be lowercase letters

If invalid:
<username> is an invalid username


Password Generation

If valid:
Convert first 4 letters to lowercase
Find ASCII sum of those characters
Take last 2 digits of username
Create password
TECH_<sum><last2digits>


Input:

MICG1109

Explanation:

micg
109+105+99+103 = 416
last2digits = 09

Output:

TECH_41609
Sample Input
LAJA1112
Sample Output
Password: TECH_40812
*/


public class M1MockQuestion3 {
	public static void main(String[] args) {
		
		String username="AKHI03les";
		String password ="";
		
		String match ="^[A-Z]{4}[0-9]{2}[a-z]{3}$";
		int value =0;
		if(!(username.matches(match))) {
			System.out.println("<"+username+">"+" is an invalid username");
		}else {
			String s = username.substring(0,5).toLowerCase();
			for(int i =0;i<=s.length()-1;i++) {
				char c= s.charAt(i);
				value += (int)'c';
				
			}
			
			String s2 = username.substring(7,9);
			
			
			
		
		password = "TECH_"+value+s2;
	}
		System.out.println(password);
		
	}

}
