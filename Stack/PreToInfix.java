
import java.util.Stack;

public class PreToInfix {
    public static void main(String[] args) {

        String s = "*+abc";

        Stack<String> st = new Stack<>();

        for (int i = s.length() - 1; i >= 0; i--) {

            char ch = s.charAt(i);

            if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'
                    || s.charAt(i) >= 'a' && s.charAt(i) <= 'z' || s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                st.push(String.valueOf(s.charAt(i)));
            }

            // Operator
            else {
                String second = st.pop();
                String first = st.pop();

                String result = "(" + second + ch + first + ")";

                st.push(result);
            }
        }

        System.out.println(st.pop());
    }
}
