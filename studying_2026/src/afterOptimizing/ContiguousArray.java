package afterOptimizing;

import java.util.HashMap;

public class ContiguousArray {

//	Given a binary array nums, return the maximum length 
//	of a contiguous subarray with an equal number of 0 
//	and 1.

	public static void main(String[] args) {

		int[] nums = { 0, 1 };
		System.out.println(findMaxLength(nums));
		int[] nums2 = { 0, 1, 1, 1, 1, 1, 0, 0, 0 };
		System.out.println(findMaxLength(nums2));
	}

	public static int findMaxLength(int[] nums) {
		HashMap<Integer, Integer> map = new HashMap<>();

		// Before processing any elements,
		// the running sum is 0 at imaginary index -1.
		map.put(0, -1);

		int currentSum = 0;
		int maxLength = 0;

		for (int i = 0; i < nums.length; i++) {

			if (nums[i] == 0) {
				currentSum--;
			} else {
				currentSum++;
			}

			if (!map.containsKey(currentSum)) {

				// Store the earliest occurrence.
				map.put(currentSum, i);

			} else {

				// Equal prefix sums mean the subarray
				// between them has a sum of zero.
				maxLength = Math.max(maxLength, i - map.get(currentSum));
			}
		}

		return maxLength;
	}
	
	//Time complexity: O(n) expected.

	//Auxiliary space complexity: O(n), since we could encounter a different running total at every position.

}
