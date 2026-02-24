package Collection;

import java.util.Stack;

public class ReverseString_Using_Stack {

    public static void main(String[] args) {

        String str = "Akhilesh";
        Stack<Character> s = new Stack<>();

        
        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        
        StringBuilder reversed = new StringBuilder();

        while (!s.isEmpty()) {
            reversed.append(s.pop());
        }

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversed);
    }
}
