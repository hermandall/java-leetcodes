package easy.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 20. Valid Parentheses
 * Difficulty: Easy
 * Pattern: Stack
 *
 * Approach:
 * Push expected closing brackets. When a closing bracket appears, it must match
 * the most recent expected bracket.
 *
 * Time: O(n)
 * Space: O(n)
 */
public final class ValidParentheses {
    private ValidParentheses() {
    }

    public static boolean isValid(String s) {
        Deque<Character> expectedClosings = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> expectedClosings.push(')');
                case '[' -> expectedClosings.push(']');
                case '{' -> expectedClosings.push('}');
                default -> {
                    if (expectedClosings.isEmpty() || expectedClosings.pop() != c) {
                        return false;
                    }
                }
            }
        }

        return expectedClosings.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}"));
    }
}
