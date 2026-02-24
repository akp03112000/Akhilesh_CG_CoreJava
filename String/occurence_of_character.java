package String;
import java.util.*;

public class occurence_of_character {
	public static void main(String[] args) {
		
		String s1 = "I am Akhilesh";
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(char c : s1.toCharArray()) {
			map.put(c,map.getOrDefault(c,0)+1);
			
		}
		System.out.println(map);
		
	}
	
	
	

}
