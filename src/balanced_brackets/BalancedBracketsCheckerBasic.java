package balanced_brackets;

import java.util.Stack;

public class BalancedBracketsCheckerBasic {
    public static void main(String[] args) {
        System.out.println(balancedBracketsChecker("()"));
        System.out.println(balancedBracketsChecker("({[]})"));
        System.out.println(balancedBracketsChecker("(]"));
        System.out.println(balancedBracketsChecker("([)]"));
        System.out.println(balancedBracketsChecker(""));
        System.out.println(balancedBracketsChecker("("));
    }

    public static boolean balancedBracketsChecker(String str) {
        String opening = "([{";
        String closing = ")]}";

        Stack<Character> brackets = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (opening.indexOf(ch) >= 0) {
                brackets.push(ch);
            } else if (!brackets.isEmpty()) {
                int idxFromClosing = closing.indexOf(ch);
                char symbolFromStack = brackets.pop();
                int idxFromOpening = opening.indexOf(symbolFromStack);

                if (idxFromOpening != idxFromClosing) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return brackets.isEmpty();
    }
}
