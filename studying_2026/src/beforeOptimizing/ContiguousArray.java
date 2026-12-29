package beforeOptimizing;

import java.util.HashMap;

public class ContiguousArray {

//	Given a binary array nums, return the maximum length 
//	of a contiguous subarray with an equal number of 0 
//	and 1.

	public static void main (String[] args) {
		
		int[] nums = {0,1};
		System.out.println(findMaxLength(nums));
		int [] nums2 = {0,1,1,1,1,1,0,0,0};
		System.out.println(findMaxLength(nums2));
	}

	public static int findMaxLength(int[] nums) {
		HashMap<Integer, Integer> map = new HashMap<>();
		map.put(0, -1);
		
		int currentSum = 0;
		int maxLength=0;
		
//		Before the loop:
//			- Initialize currentSum = 0.
//			- Initialize maxLength = 0.
//			- Create the HashMap.
//			- Record 0 → -1.
//			For each element:
//			1. If the incoming number is 0, subtract 1 from currentSum. Otherwise, add 1.
//			2. Check whether the map already contains currentSum.
//			3. If it does:
//			   - Calculate the distance between the current index and the earliest stored index.
//			   - Update maxLength.
//			4. Otherwise:
//			   - Store the current sum and current index.
//			Return maxLength.
		
		for(int i=0; i<nums.length;i++) {
			if(nums[i]==0) {
				currentSum--;
			}else {
				currentSum++;
			}
			
			if(!map.containsKey(currentSum)) {
				map.put(currentSum,i); //this is the earlist index
			}else {
//				   - Calculate the distance between the current index and the earliest stored index.
//				   - Update maxLength.
				maxLength=Math.max(maxLength,i-map.get(currentSum));
	
			}
			
		}
		return maxLength;
	}

//	inputs: nums array int
//	output: longest length of a contiguous subarray that has an event amount of 0s and 1s
//
//	my brain is immediately like, can we not do sliding window where valid window == equal number of 0s and 1s, invalid when not that --> NO. Because how do we know when to grow or shrink? Shrinking when invalid doesn't make it valid
//
//	so then prefix sums 
//	[0, 0, 1, 2, 3, 4, 5, 5, 5, 5]
//	doesn't tell us anything important
//
//	Hint: what if instead of treating a zero as zero, we treat every zero as -1 so that Whenever we have equal numbers of zeros and ones, their transformed sum is zero.
//
//	Which transforms the problem to be: Find the longest contiguous subarray whose sum equals zero. WHICH IS LIKE YESTERDAY'S PREFIX SUM PROBLEM 
//
//	original (from the problem)
//	nums = [0,1,1,1,1,1,0,0,0]
//	transformed array 
//	[-1,1,1,1,1,1,-1,-1,-1]
//	then prefix sum array:
//	[0,-1,0,1,2,3,4,3,2,1]
//
//	If a running total is positive, tells us there are more 1s than 0s
//
//	We are trying to keep track of the longest subarray whos sum = 0? 
//
//	__using yesterday's equation:
//	neededPrefix = currentSum-k
//
//	Our target for this transformed problem is 0, so k = 0
//	which means our needed prefix = currentSum - 0 or just current sum
//	- we're looking for a previous prefix sum equal to our current prefix sum!!! Because subtracting two identical running totals gives us zero
//	^ confused by this because [0,1,0,1] would give us [-1,1,-1,1]
//	or [0,-1,0,-1,0] --> so then 0 0 is the sum from index 0 and 1, which is [0,1] which is a valid subarray (it's not saying elements 0,1,2 of the original array. The prefix sum array is NOT the actual values we are looking at)
//
//	HashMap key: prefix sum (like yesterday)
//	HashMap value: earliest index
//	Answer variable: maximum length
//
//	Two equal prefix sums identify a balanced subarray. The distance between their prefix indices gives its length.
//
//	A.
//	[-1,1,-1,1,-1,1]
//	=> {0,-1,0,-1,0,-1,0}
//	B: 0,2,4,6
//	C. 0 and 6 of the prefix array
//	D. length = 6 (right-left)
//
//	Memory cue: To maximize the distance, remember the earliest occurrence. --> this is what we will store in hashmap
//
//	In this problem, we're looking at it as like, the prefix sum happens BEFORE the index of the prefix array. 
//
//	So when we initialize our hashmap, it starts with map.put(0,-1) --> which says prefix zero first occurred before index 0

}
