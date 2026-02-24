package Smart_Banking;

public abstract class Loan {
	String loanId;
	String customerName;
	int creditScore;
	
	Loan(String loanId, String customerName, int creditScore){
		this.loanId=loanId;
		this.customerName=customerName;
		this.creditScore=creditScore;
		
	}
	
	abstract double calculateInterest();
	
	abstract double calculateTotalAmount();

}
