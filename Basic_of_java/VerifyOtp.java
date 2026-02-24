
package Basic_of_java;
import java.util.Random;
import java.util.Scanner;
class VerifyOtp
{
	public static int GenerateOTP(){
	
	return new Random().nextInt(10000);
	
}
	public static String Verify(int Userotp, int Actualotp){
	
	return Userotp==Actualotp ? "Valid OTP" : "Invalid OTP";
	
}
	

  public static void main(String[] args)
 {
	Scanner sc =new Scanner(System.in);
	
	int otp =GenerateOTP();
	System.out.println("otp: "+otp);
  	System.out.println("Enter OTP: ");
  	int n =sc.nextInt();
	String res = Verify(otp,n);
	System.out.println(res);
	
	
	
}
 
}