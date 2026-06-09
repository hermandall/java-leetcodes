package easy.math;

/**
 * 9. Palindrome Number
 * Difficulty: Easy
 * Pattern: Math
 *
 * Approach:
 * Reverse only half of the number. This avoids converting to a string and also
 * avoids integer overflow from reversing the whole number.
 *
 * Time: O(log10 n)
 * Space: O(1)
 */
public final class PalindromeNumber {
    private PalindromeNumber() {
    }

    public static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }

        return x == reversedHalf || x == reversedHalf / 10;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(121));
    }
}
