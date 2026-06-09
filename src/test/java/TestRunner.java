import easy.arrays.TwoSum;
import easy.math.PalindromeNumber;
import easy.stack.ValidParentheses;

import java.util.Arrays;

public final class TestRunner {
    private static int passed = 0;
    private static int failed = 0;

    private TestRunner() {
    }

    public static void main(String[] args) {
        testTwoSum();
        testPalindromeNumber();
        testValidParentheses();

        System.out.printf("Passed: %d, Failed: %d%n", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testTwoSum() {
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSum(new int[] {2, 7, 11, 15}, 9), "Two Sum basic pair");
        assertArrayEquals(new int[] {1, 2}, TwoSum.twoSum(new int[] {3, 2, 4}, 6), "Two Sum middle pair");
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSum(new int[] {3, 3}, 6), "Two Sum duplicate values");
    }

    private static void testPalindromeNumber() {
        assertEquals(true, PalindromeNumber.isPalindrome(121), "Palindrome odd digits");
        assertEquals(false, PalindromeNumber.isPalindrome(-121), "Negative number is not palindrome");
        assertEquals(false, PalindromeNumber.isPalindrome(10), "Trailing zero is not palindrome");
        assertEquals(true, PalindromeNumber.isPalindrome(1221), "Palindrome even digits");
    }

    private static void testValidParentheses() {
        assertEquals(true, ValidParentheses.isValid("()"), "Single valid pair");
        assertEquals(true, ValidParentheses.isValid("()[]{}"), "Multiple valid pairs");
        assertEquals(false, ValidParentheses.isValid("(]"), "Mismatched pair");
        assertEquals(false, ValidParentheses.isValid("([)]"), "Wrong nesting");
        assertEquals(true, ValidParentheses.isValid("{[]}"), "Nested valid brackets");
    }

    private static void assertEquals(boolean expected, boolean actual, String label) {
        if (expected == actual) {
            pass(label);
        } else {
            fail(label, String.valueOf(expected), String.valueOf(actual));
        }
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String label) {
        if (Arrays.equals(expected, actual)) {
            pass(label);
        } else {
            fail(label, Arrays.toString(expected), Arrays.toString(actual));
        }
    }

    private static void pass(String label) {
        passed++;
        System.out.println("PASS " + label);
    }

    private static void fail(String label, String expected, String actual) {
        failed++;
        System.out.printf("FAIL %s: expected %s but got %s%n", label, expected, actual);
    }
}
