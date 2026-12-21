import java.util.Stack;

public class q4 {
    public static void main(String[] args) {

        String s = "Hello";

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
        }
        String reversed = "";

        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }

        System.out.println("Original String: " + s);
        System.out.println("Reversed String: " + reversed);
    }
}