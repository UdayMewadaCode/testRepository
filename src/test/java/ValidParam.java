package test.java;

import java.util.Stack;

public class ValidParam {
    public static void main(String[] args) {
        System.out.println(isValidParamTest());
    }

    private static boolean isValidParamTest() {
        String str = "{[()]}";
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            if (c == '{' || c == '[' || c == '(')
                stack.push(c);
            else {
                if (stack.isEmpty())
                    return false;

                char top = stack.pop();

                if (c == '}' && top != '{' ||
                        c == ']' && top != '[' ||
                        c == ')' && top != '(') {

                }

            }
        }

            return stack.isEmpty();
        }


    }
