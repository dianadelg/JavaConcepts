package afterOptimizing;

import java.util.HashSet;

public class MinSizeSubarraySum {

//	Given an array of positive integers nums and a positive integer target, return 
//	the minimal length of a subarray whose sum is greater than or equal to target. 
//	If there is no such subarray, return 0 instead.

//	target = 7, nums = [2,3,1,2,4,3]
//	Output: 2
//	Explanation: The subarray [4,3] has the minimal length under the problem constraint.

	// NOTES: only positive ints, can be a single int as the return, can have zero
	// numbers that add
	// to the target

	public static void main(String[] args) {
		int[] nums = { 2, 3, 1, 2, 4, 3 };
		int target = 7;
		System.out.println(minSubArrayLen(target, nums)); // should be 2, [4,3]

		int[] nums2 = { 1, 1, 1, 1 };
		int target2 = 7;
		System.out.println(minSubArrayLen(target2, nums2)); // should be 0

	}

	public static int minSubArrayLen(int target, int[] nums) {

		int left = 0;
		int currSum = 0;
		int smallest = Integer.MAX_VALUE;

		for (int right = 0; right < nums.length; right++) {

			// EXPAND: Add the incoming element once.
			currSum += nums[right];

			// SHRINK: As long as the window is valid.
			while (currSum >= target) {

				// Record the valid window before shrinking.
				smallest = Math.min(smallest, right - left + 1);

				// Remove the outgoing element.
				currSum -= nums[left];
				left++;
			}
		}

		// Return 0 if we never found a valid window.
		return smallest == Integer.MAX_VALUE ? 0 : smallest;
	}
	
	/*
	 * NOTE: super important
	 * In our sliding window problems, the inner while loop increases the left pointer to SHRINK the window.
	 */

}
