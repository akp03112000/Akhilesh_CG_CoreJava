package ComparatorAndComparable;
import java.util.*;
public class Sort_By_EmployeeID  implements Comparator<Comparator_DEmo_Employee> {
	    public int compare(Comparator_DEmo_Employee e1, Comparator_DEmo_Employee e2) {
	        return e1.employeeId - e2.employeeId;
	    }
	}


