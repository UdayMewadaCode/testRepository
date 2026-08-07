package test.java;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
       System.out.println( isValidParam());

    }

    private static boolean isValidParam() {
        String string = "{([])}";

        Stack<Character> stack = new Stack<>();

        for (char c : string.toCharArray()) {
            if (c == '{' || c == '[' || c == '(') {
                stack.push(c);
            } else{
            if(stack.isEmpty()) return false;
            char top=stack.pop();
            if((c=='}' && top !='{')||
                (c==']' && top !='[')||
                (c==')' && top !='(')){
                return false;
               }
            }

        }
        return stack.isEmpty();
    }
}
