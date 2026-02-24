package ComparatorAndComparable;
import java.util.*;
public class Sort_By_Salary implements Comparator<Comparator_DEmo_Employee> {
	    public int compare(Comparator_DEmo_Employee e1, Comparator_DEmo_Employee e2) {
	        return Double.compare(e1.salary, e2.salary);
	    }
	}



