package Smart_Banking;

public class VehicleLoan extends Loan{
	
	String vehicleType;
	double vehicleCost;
	VehicleLoan(String loanId, String customerName, int creditScore, String vehicleType, double vehicleCost){
		super(loanId,customerName,creditScore);
		this.vehicleType=vehicleType;
		this.vehicleCost=vehicleCost;
	}
    @Override
	double calculateInterest() {
		double rate =(creditScore>750)?6.5:7.5;
		return (vehicleCost * rate )/100;
	}
	@Override
	double calculateTotalAmount() {
		return vehicleCost+calculateInterest();
	}



}
