package afterOptimizing;

public class MaxAvgSubarrayI {

	// Memory cue for fixed-size Sliding Window: Build once. Subtract what leaves.
	// Add what enters. Reuse the sum.

	/*
	 * You are given an integer array nums consisting of n elements, and an integer
	 * k.
	 * 
	 * Find a contiguous subarray whose length is equal to k that has the maximum
	 * average value and return this value.
	 * 
	 * Constraints: - The array is nonempty. - 1 <= k <= nums.length - Elements can
	 * be negative, positive or zero. Example nums = [1, 12, -5, -6, 50, 3] k = 4
	 * Answer = 51/4 = 12.75
	 */

	public static void main(String[] args) {
		int[] nums = {1,12,-5,-6,50,3};
		int k = 4;
		System.out.println(findMaxAverage(nums, k));
	}
	
	//additional way to do:
//	public static double findMaxAverage(int[] nums, int k) {
//        double maxAvg;
//        int left=0;
//        int right=k;
//        int currSum=0;
//
//        while(left<right){
//            currSum+=nums[left];
//            left++;
//        }
//
//        maxAvg = (double)currSum/k;
//
//        while(right<nums.length){
//            currSum+=nums[right];
//            currSum-=nums[right-k];
//            maxAvg=Math.max(maxAvg,(double)currSum/k);
//            right++;
//        }
//        return maxAvg;
//    }

	public static double findMaxAverage(int[] nums, int k) {
		int left = 0;
		int right = left + k;
		int currSum = 0;
		int maxSum;

		// Build the initial window.
		for (int i = left; i < right; i++) {
			currSum += nums[i];
		}

		maxSum = currSum;

		// Slide the existing window.
		while (right < nums.length) {
			currSum = currSum - nums[left];
			currSum = currSum + nums[right];

			left++;
			right = left + k;

			maxSum = Math.max(currSum, maxSum);
		}

		return (double) maxSum / k;
	}
	
	//this is easier to think about it as the window, at least in my opinion
	//so I started with continous substring, and then went to this
//	
//	Time complexity: O(n)
//
//	Auxiliary space complexity: O(1)
}
