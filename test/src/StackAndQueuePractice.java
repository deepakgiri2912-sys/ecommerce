import java.util.Stack;

public class StackAndQueuePractice {

    //16. Balanced parentheses
    static boolean isBalanced(String s) {
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if ("({[".indexOf(c) >= 0) st.push(c);
            else {
                if (st.isEmpty()) return false;
                char o = st.pop();
                if ((c == ')' && o != '(') ||
                        (c == '}' && o != '{') ||
                        (c == ']' && o != '[')) return false;
            }
        }
        return st.isEmpty();
    }
//19. Next greater element
static void nextGreater(int[] arr) {
    Stack<Integer> st = new Stack<>();
    for (int i = arr.length - 1; i >= 0; i--) {
        while (!st.isEmpty() && st.peek() <= arr[i]) st.pop();
        System.out.println(arr[i] + " -> " + (st.isEmpty() ? -1 : st.peek()));
        st.push(arr[i]);
    }
}
//20. Postfix evaluation
static int evaluatePostfix(String exp) {
    Stack<Integer> st = new Stack<>();
    for (char c : exp.toCharArray()) {
        if (Character.isDigit(c))
            st.push(c - '0');
        else {
            int b = st.pop(), a = st.pop();
            st.push(switch (c) {
                case '+' -> a + b;
                case '-' -> a - b;
                case '*' -> a * b;
                default -> a / b;
            });
        }
    }
    return st.pop();
}

}
