package method_overiding;

public class mobile {
	public static void mobileupdate(long number) {
		int count=0;
		while(number >=0) {
			number =number%10;
			count++;
			number = number/10;
			
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		mobileupdate(8795032869l);
		//System.outprintln(count);	
		}

}
