package TCS;

import java.util.Stack;

public class ValisParanthesis {
    public static void main(String[] args) {
        String str="{([])}";
        System.out.print(isValidParanthesis(str));
    }

    private static boolean isValidParanthesis(String str) {
        Stack<Character>stack= new Stack<>();

        for(char ch: str.toCharArray()) {
            if (ch == '{' || ch == '(' || ch == '[') {
                stack.push(ch);
                continue;
            }
            if (stack.isEmpty()) {
                return false;
            }
            char top = stack.pop();

               if ((ch == '}' && top != '{' ||
                    ch == ')' && top != '(' ||
                    ch == ']' && top != '[')) {
                return false;
            }
        }


        return stack.isEmpty();

    }
}
