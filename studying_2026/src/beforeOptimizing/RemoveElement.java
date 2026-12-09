package beforeOptimizing;

import java.util.Arrays;

public class RemoveElement {

	/*
	 * LEETCODE #27 - REMOVE ELEMENT Difficulty: Easy Date Completed: December 8,
	 * 2026 Pattern: Two Pointers - Opposite Ends / In-Place Removal
	 *
	 * FAANG 2027 MILESTONE: Independently identified the pattern, designed the
	 * algorithm, walked through an example, and implemented the correct solution on
	 * the FIRST coding attempt without implementation hints! WOOOOOOOOOOOOOOO
	 *
	 * Independently identified the correct time and space complexity and correctly
	 * reasoned through the all-elements-removed edge case.
	 *
	 * ------------------------------------------------------------ PROBLEM
	 * DESCRIPTION ------------------------------------------------------------
	 *
	 * Given an integer array nums and an integer val, remove all occurrences of val
	 * from nums in place.
	 *
	 * The order of the remaining elements may be changed.
	 *
	 * Return k, the number of elements in nums that are not equal to val.
	 *
	 * The first k elements of nums must contain all the elements that are not equal
	 * to val.
	 *
	 * It does not matter what remains beyond the first k elements.
	 *
	 * INPUT: - int[] nums: array of integers - int val: value to be removed
	 *
	 * OUTPUT: - int k: number of remaining valid elements
	 *
	 * Example 1:
	 *
	 * Input: nums = [0,1,2,2,3,0,4,2], val = 2 Output: 5, nums = [0,1,4,0,3,_,_,_]
	 *
	 * Example 2:
	 *
	 * Input: nums = [3,2,2,3], val = 3 Output: 2, nums = [2,2,_,_]
	 *
	 * Example 3:
	 *
	 * Input: nums = [2,2,2], val = 2 Output: 0, nums = [_,_,_]
	 *
	 * ------------------------------------------------------------ PATTERN
	 * RECOGNITION ------------------------------------------------------------
	 *
	 * Recognition cues:
	 *
	 * - Remove elements IN PLACE. - Only the first k elements matter. - The order
	 * of the remaining elements does NOT matter. - Elements beyond k do not matter.
	 *
	 * Because order does not matter, we can move unwanted elements to the end of
	 * the array instead of shifting all subsequent elements to the left.
	 *
	 * This is a variation of the two-pointer pattern where the pointers start at
	 * opposite ends and move toward each other.
	 *
	 * Unlike Remove Duplicates from Sorted Array (#26), we do not need to preserve
	 * the original order of the retained elements.
	 *
	 * The input array also does NOT need to be sorted.
	 *
	 * ------------------------------------------------------------ APPROACH
	 * ------------------------------------------------------------
	 *
	 * read: Starts at index 0. Examines elements from the beginning of the array.
	 * Also represents the number of confirmed valid elements.
	 *
	 * write: Starts at nums.length - 1. Represents the last index of the remaining
	 * unprocessed region and a potential source of a valid replacement element.
	 *
	 * Three possible scenarios:
	 *
	 * 1. nums[read] is NOT equal to val: - The current element is valid. - Keep it
	 * where it is. - Increment read.
	 *
	 * 2. nums[read] AND nums[write] are equal to val: - Neither element is valid. -
	 * Decrement write to exclude the unwanted element at the end. - Do NOT
	 * increment read because it still contains val.
	 *
	 * 3. nums[read] equals val, but nums[write] does not: - Swap the two elements.
	 * - The valid element is now at read. - Increment read because this position is
	 * now valid. - Decrement write because the unwanted element has been moved to
	 * the discarded region.
	 *
	 * Continue until the pointers cross.
	 *
	 * ------------------------------------------------------------ LOOP INVARIANT
	 * ------------------------------------------------------------
	 *
	 * Indices 0 through read - 1: Confirmed valid elements.
	 *
	 * Indices read through write: Elements that still need to be processed.
	 *
	 * Indices write + 1 through nums.length - 1: Discarded elements that no longer
	 * matter.
	 *
	 * Every iteration reduces the size of the unprocessed region.
	 *
	 * ------------------------------------------------------------ TIME COMPLEXITY:
	 * O(n) ------------------------------------------------------------
	 *
	 * Although we use two pointers, we are not performing two independent
	 * traversals or using nested loops.
	 *
	 * During every iteration, at least one pointer moves:
	 *
	 * - read increases - write decreases - or both pointers move toward each other
	 *
	 * Neither pointer ever reverses direction.
	 *
	 * The unprocessed region shrinks by at least one element during each iteration.
	 *
	 * Therefore, there can be at most n iterations, where n is the length of nums.
	 *
	 * Each comparison, assignment, and swap takes constant time.
	 *
	 * Overall time complexity: O(n).
	 *
	 * ------------------------------------------------------------ AUXILIARY SPACE
	 * COMPLEXITY: O(1) ------------------------------------------------------------
	 *
	 * We modify the original array in place.
	 *
	 * We only use a constant number of additional variables:
	 *
	 * - read - write - temp (used for swapping)
	 *
	 * The number of additional variables does not increase as the input array
	 * grows.
	 *
	 * No additional arrays, lists, or other data structures are created by the
	 * removeElement method.
	 *
	 * Overall auxiliary space complexity: O(1).
	 *
	 * ------------------------------------------------------------ IMPORTANT
	 * LESSONS / COMMON TRAPS
	 * ------------------------------------------------------------
	 *
	 * 1. Use read <= write, NOT read < write.
	 *
	 * When the pointers meet, there is still one unprocessed element that must be
	 * evaluated.
	 *
	 * 2. Use a regular while loop instead of a do-while loop.
	 *
	 * An empty array would initialize read to 0 and write to -1. The condition must
	 * be checked before accessing any array elements.
	 *
	 * 3. Do not increment read if both pointer values equal val.
	 *
	 * The element at read has not been replaced with a valid element yet.
	 *
	 * 4. Return read, NOT write.
	 *
	 * read represents the number of confirmed valid elements. write represents an
	 * index, not the number of elements.
	 *
	 * 5. No special handling is required if every element equals val.
	 *
	 * Example: nums = [2,2,2], val = 2
	 *
	 * read remains 0. write decreases from 2 to 1 to 0 to -1. The loop terminates
	 * because read > write. Return read, which is 0.
	 *
	 * We do NOT need to return an empty array or create a new array. The method
	 * returns an integer. And anything beyond k numbers doesn't matter, so anything beyond 0 numbers can be 
	 * whatever. Hence why we can keep [2,2,2]
	 *
	 * 6. Remember physical length vs. logical length.
	 *
	 * Java arrays have a fixed physical length. Returning k tells the caller how
	 * many elements are valid.
	 *
	 * Elements beyond index k - 1 can be ignored.
	 *
	 * ------------------------------------------------------------ MEMORY CUE
	 * ------------------------------------------------------------
	 *
	 * Order does not matter? Replace unwanted elements with valid elements from the
	 * end.
	 *
	 * Keep the valid prefix. Shrink the unprocessed region. Stop when the pointers
	 * cross.
	 */

	public static int removeElement(int[] nums, int val) {

		int read = 0;
		int write = nums.length - 1;

		// Continue until all elements have been processed.
		// Include the case where both pointers are at the same index.
		while (read <= write) {

			// Check if the current element needs to be removed.
			if (nums[read] == val) {

				// Check if the element at the end is a valid
				// replacement for the unwanted element at read.
				if (nums[write] != val) {

					// Swap the unwanted element with the valid
					// element from the end of the array.
					int temp = nums[write];
					nums[write] = nums[read];
					nums[read] = temp;

					// The element at read is now valid.
					read++;
				}

				// Whether we swapped or both elements equaled val,
				// the element at write can now be excluded.
				write--;

			} else {

				// The current element is already valid.
				// Keep it and move to the next element.
				read++;
			}
		}

		// read represents the total number of valid elements.
		return read;
	}

	public static void main(String[] args) {

		// Test 1: Multiple occurrences of val.
		int[] nums1 = { 0, 1, 2, 2, 3, 0, 4, 2 };
		testRemoveElement(nums1, 2, 5);

		// Test 2: Unwanted elements at both ends.
		int[] nums2 = { 3, 2, 2, 3 };
		testRemoveElement(nums2, 3, 2);

		// Test 3: Every element needs to be removed.
		int[] nums3 = { 2, 2, 2 };
		testRemoveElement(nums3, 2, 0);

		// Test 4: No elements need to be removed.
		int[] nums4 = { 1, 3, 4 };
		testRemoveElement(nums4, 2, 3);

		// Test 5: Empty array.
		int[] nums5 = {};
		testRemoveElement(nums5, 2, 0);

		// Test 6: Single unwanted element.
		int[] nums6 = { 2 };
		testRemoveElement(nums6, 2, 0);

		// Test 7: Single valid element.
		int[] nums7 = { 1 };
		testRemoveElement(nums7, 2, 1);
	}

	/*
	 * Helper method for testing removeElement.
	 *
	 * Arrays.copyOf() is used ONLY for displaying the valid prefix. It is not part
	 * of the removeElement algorithm and therefore does not affect the algorithm's
	 * auxiliary space complexity.
	 */
	private static void testRemoveElement(int[] nums, int val, int expectedK) {

		System.out.println("Original array: " + Arrays.toString(nums));

		System.out.println("Value to remove: " + val);

		int k = removeElement(nums, val);

		System.out.println("Modified array: " + Arrays.toString(nums));

		System.out.println("Valid elements: " + Arrays.toString(Arrays.copyOf(nums, k)));

		System.out.println("Returned k: " + k);
		System.out.println("Expected k: " + expectedK);
		System.out.println("Count test passed: " + (k == expectedK));

		System.out.println("--------------------------------");
	}
}