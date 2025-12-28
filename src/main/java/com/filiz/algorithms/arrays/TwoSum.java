/**
 * Problem: Two Sum
 * Difficulty: Easy
 * Description: Given an array of integers, find the indices of the two numbers
 *  that add up to a specific target. Each input has exactly one solution and
 *  you cannot use the same element twice.
 * Approach: Use HashMap for O(n) solution.
 * Example: nums = [1,6,11,15], target = 7 → Output: [0,1]
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

package main.java.com.filiz.algorithms.arrays;

import java.util.HashMap;
import java.util.Map;

class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }
        return nums;
    }
}
