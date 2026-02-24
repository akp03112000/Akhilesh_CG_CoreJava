package Collection;
import java.util.ArrayList;
public class ArrayList_Demo {
	
	public static void main(String[] args) {
		ArrayList names = new ArrayList();


		names.add("Akhilesh");
		names.add("Rahul");
		names.add("Vikash");
		names.add(5);
		names.add("axz");

		System.out.println(names);
		if(names.contains("axz")){
			names.remove("axz");
		}else {
			System.out.println(names);
		}
		
		System.out.println(names);



	}

}
