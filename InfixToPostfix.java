import java.util.ArrayDeque;
import java.util.Deque;

public class InfixToPostfix {
    static int precedence(char op) {
        return switch (op) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    static boolean isRightAssociative(char op) {
        return op == '^';
    }

    static String convert(String infix) {
        StringBuilder output = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : infix.toCharArray()) {
            if (Character.isWhitespace(ch)) continue;

            if (Character.isLetterOrDigit(ch)) {
                output.append(ch);
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop());
                }
                if (!stack.isEmpty()) {
                    stack.pop(); // remove '('
                }
            } else {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    char top = stack.peek();
                    int pCurr = precedence(ch);
                    int pTop = precedence(top);
                    if (pTop > pCurr || (pTop == pCurr && !isRightAssociative(ch))) {
                        output.append(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            output.append(stack.pop());
        }
        return output.toString();
    }

    public static void main(String[] args) {
        String[] expressions = {
                "a+b*(c^d-e)^(f+g*h)-i",
                "(A+B)*(C-D)"
        };
        for (String expr : expressions) {
            System.out.println("Infix:   " + expr);
            System.out.println("Postfix: " + convert(expr));
            System.out.println();
        }
    }
}
