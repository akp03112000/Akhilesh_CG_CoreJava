package ComparatorAndComparable;

import java.util.Comparator;

	
class Sort_By_Name implements Comparator<Comparator_DEmo_Employee> {
	    public int compare(Comparator_DEmo_Employee e1, Comparator_DEmo_Employee e2) {
	        return e1.name.compareTo(e2.name);
	    }
	}



