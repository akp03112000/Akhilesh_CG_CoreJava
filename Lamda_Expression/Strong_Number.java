package Lamda_Expression;
import java.util.ArrayList;
import java.util.List;

public class Strong_Number {

	    public static void main(String[] args) {

	        List<Integer> list = new ArrayList<>();

	        // add 10 elements
	        for (int i = 1; i <= 10; i++) {
	            list.add(i);
	        }

	        System.out.println("Numbers divisible by 3:");

	        list.stream()
	            .filter(n -> n % 3 == 0)
	            .forEach(System.out::println);
	    }
	


}
