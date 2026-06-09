package easy.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 * 1. Two Sum
 * Difficulty: Easy
 * Pattern: Hash Map
 *
 * Approach:
 * Store each visited value with its index. For each number, check whether the
 * complement has already been seen.
 *
 * Time: O(n)
 * Space: O(n)
 */
public final class TwoSum {
    private TwoSum() {
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] {seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }

        throw new IllegalArgumentException("No valid pair found");
    }

    public static void main(String[] args) {
        int[] result = twoSum(new int[] {2, 7, 11, 15}, 9);
        System.out.println(Arrays.toString(result));
    }
}
