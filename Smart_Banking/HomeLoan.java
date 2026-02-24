package Smart_Banking;

public class HomeLoan extends Loan{
	double  propertyValue;
	int tenure;
	
	HomeLoan(String loanId, String customerName, int creditScore, double propertyValue, int tenure){
		super(loanId,customerName,creditScore);
		this.propertyValue=propertyValue;
		this.tenure=tenure;
	}
	
	double calculateInterest() {
		double rate =(creditScore>750)?6.5:7.5;
		return (propertyValue * rate * tenure)/100;
	}
	
	double calculateTotalAmount() {
		return propertyValue+calculateInterest();
	}
	
	void display() {
		System.out.println("Home loan Intrest: "+calculateInterest());
		System.out.println("Total Amount with Intrest: "+calculateTotalAmount());
		
	}

}
