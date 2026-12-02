package beforeOptimizing;

public class BinarySearch {
	
//	Given an array of integers nums sorted in ascending order and an integer target, return the index of target if it exists. Otherwise, return -1.
//	You must write an algorithm with O(log n) runtime complexity.
	
//	Input: nums = [-1, 0, 3, 5, 9, 12], target = 9
//	Output: 4
	
	public static void main(String[] args) {
		int[] nums = {-1, 0, 3, 5, 9, 12};
		System.out.println(binarySearch(nums, 9)); //return 4
		
		int[] nums2 = {-1, 0, 3, 5, 9, 12};
		System.out.println(binarySearch(nums2, 20)); //returns -1
		
		int[] nums3 = {3};
		System.out.println(binarySearch(nums3, 3)); //single element, returns 0
		
		int[] nums4 = {1, 3, 5, 7, 8, 9, 10};
		System.out.println(binarySearch(nums4, 10)); //target at either end of array, returns 6
		
	}
	
	public static int binarySearch(int[] nums, int target) {
		
		int l = 0;
		int r = nums.length-1;		
		//algo -- divide in 2 -- check index. If index == target, return
		
		do {
			int currIndex = (l+r)/2;
			if(nums[currIndex]==target) {
				return currIndex; 
			}
			
			if(nums[currIndex]<target) {
				l=currIndex+1;
			}else {
				r=currIndex-1;
			}
		}while(l<=r);
		
		return -1; //if we get to here, not found
	}
	
	//use a regular while loop to handle empty list case
}
