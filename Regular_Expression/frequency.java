package Regular_Expression;
import java.util.*;
import java.util.stream.*;


public class frequency {
	public static void main(String[] args) {
		String str = "Akhilesh is good";
		Map<String, Long> wordCount = Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(word->word,Collectors.counting()));
		System.out.println(wordCount);
	}

}
