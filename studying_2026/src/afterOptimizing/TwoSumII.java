package afterOptimizing;

//Same as before optimzing!!! I got it!

public class TwoSumII {
//	
//	Problem description
//	Given a 1-indexed integer array numbers sorted in non-decreasing order, find two numbers whose sum equals target.
//
//	Return the two indices in increasing order as an integer array of length two.
//
//	You are guaranteed exactly one solution, and you cannot use the same element twice.
//
//	Your solution must use constant extra space.

//	Input: numbers = [2, 7, 11, 15], target = 9
//	Output: [1, 2]

	public static void main(String[] args) {
		int[] nums = { 2, 7, 11, 15 };
		int target = 9;

		int[] result = twoSum(nums, target);
		System.out.println(result[0] + "," + result[1]);
	}

	public static int[] twoSum(int[] numbers, int target) {
		int left = 0;
		int right = numbers.length - 1;

		while (left < right) {
			int sum = numbers[left] + numbers[right];
			if (sum == target) {
				return new int[] { left + 1, right + 1 }; // since 1-based array
			}

			if (sum < target) {
				left++;
			} else {
				right--;
			}

		}
		return new int[] {}; // A solution is guaranteed by the problem,
		// but Java requires a return on this execution path.

	}

	/*
	 * TIME COMPLEXITY: O(n)
	 *
	 * We initialize two pointers at opposite ends of the array. During each
	 * unsuccessful iteration, exactly one pointer moves toward the other.
	 *
	 * The initial distance between the pointers is n - 1. Therefore, we perform at
	 * most n - 1 iterations.
	 *
	 * Neither pointer reverses direction or restarts its search. Each iteration
	 * performs constant-time operations.
	 *
	 * Overall time complexity: O(n).
	 *
	 *
	 * AUXILIARY SPACE COMPLEXITY: O(1)
	 *
	 * We use a constant number of integer variables: left, right, and sum.
	 *
	 * We do not create any additional data structures that grow with the size of
	 * the input.
	 *
	 * Even our returned array contains exactly two elements when a solution is
	 * found, regardless of input size.
	 *
	 * Overall space complexity: O(1).
	 */

}
