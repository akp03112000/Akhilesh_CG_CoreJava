package ComparatorAndComparable;
import java.util.*;
public class Main {
	
	    public static void main(String[] args) {

	        ArrayList<Comparator_DEmo_Employee> list = new ArrayList<>();

	        list.add(new Comparator_DEmo_Employee(103, "Akhilesh", 24, 2, 45000, "Analyst"));
	        list.add(new Comparator_DEmo_Employee(101, "Rahul", 26, 4, 60000, "Developer"));
	        list.add(new Comparator_DEmo_Employee(105, "Neha", 23, 1, 40000, "Tester"));
	        list.add(new Comparator_DEmo_Employee(102, "Sneha", 28, 6, 80000, "Manager"));

	        System.out.println("---- Sort by Name ----");
	        Collections.sort(list, new Sort_By_Name());
	        list.forEach(System.out::println);
	        
	        System.out.println("\n---- Sort by Age ----");
	        Collections.sort(list, new Sort_By_Age());
	        list.forEach(System.out::println);

	        System.out.println("\n---- Sort by Salary ----");
	        Collections.sort(list, new Sort_By_Salary());
	        list.forEach(System.out::println);

	        System.out.println("\n---- Sort by Role ----");
	        Collections.sort(list, new Sort_By_Role());
	        list.forEach(System.out::println);

	        System.out.println("\n---- Sort by Experience ----");
	        Collections.sort(list, new Sort_By_Experiance());
	        list.forEach(System.out::println);

	        System.out.println("\n---- Sort by Employee ID ----");
	        Collections.sort(list, new Sort_By_EmployeeID());
	        list.forEach(System.out::println);
	    }

}
