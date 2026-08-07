package PR1;

import java.util.Stack;

public class ValidParam {
    public static void main(String[] args) {
        System.out.println(validParam());
    }

    private static boolean validParam() {
        String str = "{([])}";

        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '{' || ch == '(' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (ch == '}' && top != '{') return false;
                if (ch == ')' && top != '(') return false;
                if (ch == ']' && top != '[') return false;
              }

            }
            return stack.isEmpty();
        }
}
