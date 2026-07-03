import java.util.*;

class Solution {
    public int calculate(String s) {
        int result = 0;
        int sign = 1;
        int num = 0;

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            }

            else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            }

            else if (c == '(') {
                // push current state
                stack.push(result);
                stack.push(sign);

                // reset
                result = 0;
                sign = 1;
            }

            else if (c == ')') {
                result += sign * num;
                num = 0;

                result *= stack.pop(); // sign
                result += stack.pop(); // previous result
            }
        }

        // last number
        result += sign * num;

        return result;
    }
}