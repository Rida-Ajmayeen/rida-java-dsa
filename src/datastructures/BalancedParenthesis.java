package datastructures;
import java.util.Stack;

public class BalancedParenthesis {

    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } 
            // Process closing brackets
            else {
                if (!stack.isEmpty()) {
                    if ((stack.peek() == '{' && ch == '}') ||
                        (stack.peek() == '[' && ch == ']') ||
                        (stack.peek() == '(' && ch == ')')) {
                        stack.pop();
                    } else {
                        return false; // Mismatched closing bracket
                    }
                } else {
                    return false; // Closing bracket without matching opening
                }
            }
        }

        // If stack is empty, all brackets matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String s1 = "[]{()[]}";
        String s2 = "{){(])(";

        System.out.println(isBalanced(s1) ? "Balanced" : "Not Balanced");
        System.out.println(isBalanced(s2) ? "Balanced" : "Not Balanced");
    }
}
