
import java.util.Stack;

public class InfixToPostfix {

    static int precedence(char ch) {
        if (ch == '^')
            return 3;
        if (ch == '*' || ch == '/')
            return 2;
        if (ch == '+' || ch == '-')
            return 1;

        return -1;
    }

    public static void main(String[] args) {

        String s = "a+b*c";

        Stack<Character> st = new Stack<>();
        String ans = "";

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Operand
            if (Character.isLetterOrDigit(ch)) {
                ans += ch;
            }

            // Opening bracket
            else if (ch == '(') {
                st.push(ch);
            }

            // Closing bracket
            else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    ans += st.pop();
                }
                st.pop();
            }

            // Operator
            else {
                while (!st.isEmpty() && st.peek() != '(' &&
                        (precedence(st.peek()) > precedence(ch) ||
                        (precedence(st.peek()) == precedence(ch) && ch != '^'))) {

                    ans += st.pop();
                }

                st.push(ch);
            }
        }

        // Pop remaining operators
        while (!st.isEmpty()) {
            ans += st.pop();
        }

        System.out.println("Postfix: " + ans);
    }
}
