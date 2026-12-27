package beforeOptimizing;

import java.util.HashSet;

public class MinSizeSubarraySum {
	
//	Given an array of positive integers nums and a positive integer target, return 
//	the minimal length of a subarray whose sum is greater than or equal to target. 
//	If there is no such subarray, return 0 instead.
	
//	target = 7, nums = [2,3,1,2,4,3]
//	Output: 2
//	Explanation: The subarray [4,3] has the minimal length under the problem constraint.
	
	//NOTES: only positive ints, can be a single int as the return, can have zero numbers that add
	//to the target

	public static void main(String[] args) {
		int[] nums = {2,3,1,2,4,3};
		int target = 7;
		System.out.println(minSubArrayLen(target, nums));
	}
	
    public static int minSubArrayLen(int target, int[] nums) {
		HashSet<Integer> windowNums = new HashSet<Integer>(); 
		int shortest = Integer.MAX_VALUE;; //keep track of length
		int currentSum = 0;
		int l = 0; 
		for(int r=0; r<nums.length; r++) { 
			while(currentSum>target) {
				windowNums.remove(nums[l]);
				currentSum-=nums[l];
				l++;
			}
			
			//if out here, means window is valid. Check for == target
			if(currentSum>=target) {
				int w = (r-l)+1;
				shortest=Math.min(shortest, w); //if so, update to new longest window
			}
			
			windowNums.add(nums[r]);
			currentSum+=nums[r];
		}
		
		return shortest;

    }

}
