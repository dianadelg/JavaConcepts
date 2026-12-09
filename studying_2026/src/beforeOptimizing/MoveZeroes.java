package beforeOptimizing;

public class MoveZeroes {

//	Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
//
//	Note that you must do this in-place without making a copy of the array.
//
//	 
//
//	Example 1:
//
//	Input: nums = [0,1,0,3,12]
//	Output: [1,3,12,0,0]

	public static void main(String[] args) {
		int[] nums = { 0, 1, 2, 0, 4 };
		moveZeroes(nums);
	}

	public static void moveZeroes(int[] nums) {

		int read = 0;
		int write = 0;

		while (read < nums.length) {
			if (nums[read] != 0) {
				nums[write] = nums[read];
				if (read != write) {
					nums[read] = 0;
				}
				write++;
			}
			read++;
		}
		for (int num : nums) {
			System.out.print(num + " ");
		}
	}

	/*
	 * inputs: nums array output: void but sorted array, same array, where numbers
	 * are still in their relative order and all zeroes are moved to the end EX:
	 * Input: nums = [0,1,0,3,12] Output: [1,3,12,0,0]
	 * 
	 * differs from yesterday's problem because the non-zero numbers must still be
	 * in relative order, so we can no longer swap where there's a zero with another
	 * digit
	 * 
	 * instead of moving zeroes to the end, why don't we move non-zeroes to the
	 * front?
	 * 
	 * so [0,1,0,3,12] read = index 0, val 0 write = index 0, val 0 if nums[read] !=
	 * 0, put nums[read] into nums[write], nums[read]=0, increase read and write
	 * else if nums[read] == 0, increase read
	 * 
	 * so [0,1,0,3,12] read == index 0 val 0 write == index 0 val 0 if nums[read]==0
	 * which it does, increase read
	 * 
	 * read == index 1, val 1 write == index 0, val 0 if nums[read]!=0,
	 * nums[write]=nums[read]. nums[read]=0 read++ write++
	 * 
	 * [1,0,0,3,12] read = index 2, val 0 write = index 1, val 0 if nums[read] == 0,
	 * increase read
	 * 
	 * [1,0,0,3,12] read = index 3, val 3 write = index 1, val 0 if nums[read]!=0,
	 * nums[write]=nums[read]. nums[read]=0 read++ write++
	 * 
	 * [1,3,0,0,12] read = index 4, val 12 write = index 2, val 0 if nums[read]!=0,
	 * nums[write]=nums[read]. nums[read]=0 read++ write++
	 * 
	 * [1,3,12,0,0]
	 * 
	 * 
	 * [1,0,3] if nums[read]!=0, nums[write]=nums[read], if(read==write){do not do
	 * nums[read]=0}
	 * 
	 * what about [1,1,0]
	 * 
	 */

}
