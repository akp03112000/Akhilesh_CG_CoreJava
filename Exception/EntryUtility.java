package Exception;
import java.util.Scanner;

public class EntryUtility {
	public boolean validateEmployeeId(String employeeId) throws InvalidEntryException{
		if(employeeId.length() != 10 || !employeeId.startsWith("GOAIR")) {
			throw new InvalidEntryException("Invalid entry details");
		}
		return true;
	}
	public boolean validateDuration(int duration) throws InvalidEntryException{
		if(duration <1 || duration>5) {
			throw new InvalidEntryException("InvalidEntryException");
		}
		return true;
	}
	
	public static void main(String[] args) {
		
	}

}
