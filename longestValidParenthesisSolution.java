import java.util.*;

public class longestValidParenthesisSolution {

    public static int helperFunct(String str) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); 

        int maxlen = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxlen = Math.max(maxlen, i - stack.peek());
                }
            }
        }

        return maxlen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        
        for (char ch : str.toCharArray()) {
            if (ch != '(' && ch != ')') {
                System.out.println("Invalid input");
                return;
            }
        }

        System.out.println(helperFunct(str));

        sc.close();
    }
}