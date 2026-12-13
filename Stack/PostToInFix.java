
import java.util.Stack;

public class PostToInFix {
    public static void main(String[] args) {

        String s = "ab+c*";

        Stack<String> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'
                    || s.charAt(i) >= 'a' && s.charAt(i) <= 'z' || s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                st.push(String.valueOf(s.charAt(i)));
            }

            // Operator
            else {
                String second = st.pop();
                String first = st.pop();

                String result = "(" + first + ch + second + ")";

                st.push(result);
            }
        }

        System.out.println(st.pop());
    }
}
