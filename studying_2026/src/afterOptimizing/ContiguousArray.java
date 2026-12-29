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
			}//this is the equivalent to transforming 0 to -1 as we go, without modifying the input array or creating a new array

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
	
	/*
	 * This approach makes more sense to me, but it does require modifying the input array. We need to clarify if we can do this
	 * in this problem, we can
	 * 
	 * public static int findMaxLength(int[] nums) {

    // Transform the problem into finding
    // the longest subarray with sum 0.
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] == 0) {
            nums[i] = -1;
        }
    }

    int sum = 0;
    int maxLength = 0;

    // Key: prefix sum
    // Value: earliest index
    Map<Integer, Integer> map = new HashMap<>();

    map.put(0, -1);

    for (int i = 0; i < nums.length; i++) {

        sum += nums[i];

        if (map.containsKey(sum)) {
            int earliestIndex = map.get(sum);
            int length = i - earliestIndex;

            maxLength = Math.max(maxLength, length);
        } else {
            map.put(sum, i);
        }
    }

    return maxLength;
}
	 */

}
