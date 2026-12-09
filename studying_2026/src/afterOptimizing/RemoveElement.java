package afterOptimizing;

import java.util.Arrays;

public class RemoveElement {

	public static int removeElement(int[] nums, int val) {
		int read = 0;
		int write = nums.length - 1;
		while (read <= write) {
			if (nums[read] == val) {
				if (nums[write] != val) {
					//nums[write] = nums[read]; //we actually do not need to do a full swap! This is the optimization
					nums[read] = nums[write];
					read++;
				}
				write--;
			} else {
				read++;
			}
		}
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
	
	//O(n) runtime
	//O(1) space (see reasoning from Remove Element in before optimization part)
	
	/*
	 * ============================================================
	 * ALTERNATIVE APPROACH - COPY AND RECHECK
	 * ============================================================
	 *
	 * Discussed after independently solving the original problem.
	 *
	 * We can simplify our implementation further by eliminating
	 * the inner if statement:
	 *
	 *     if (nums[write] != val)
	 *
	 * However, we must also change WHEN we increment read.
	 *
	 * ALTERNATIVE IMPLEMENTATION:
	 *
	 * public static int removeElement(int[] nums, int val) {
	 *
	 *     int read = 0;
	 *     int write = nums.length - 1;
	 *
	 *     while (read <= write) {
	 *
	 *         if (nums[read] == val) {
	 *             nums[read] = nums[write];
	 *             write--;
	 *         } else {
	 *             read++;
	 *         }
	 *     }
	 *
	 *     return read;
	 * }
	 *
	 * ------------------------------------------------------------
	 * WHY CAN WE REMOVE THE INNER IF STATEMENT?
	 * ------------------------------------------------------------
	 *
	 * In our original approach, we checked whether nums[write]
	 * was valid BEFORE copying it into nums[read].
	 *
	 * If it was valid, we copied it and incremented read.
	 *
	 * If it was invalid, we only decremented write.
	 *
	 * However, our outer if statement already checks whether
	 * nums[read] contains an unwanted value:
	 *
	 *     if (nums[read] == val)
	 *
	 * Therefore, instead of checking the replacement BEFORE
	 * copying it, we can copy it and allow the next iteration
	 * to check whether the replacement is valid.
	 *
	 * We are NOT eliminating validation.
	 * We are reusing validation that already exists in our loop.
	 *
	 * IMPORTANT:
	 *
	 * We cannot increment read immediately after copying because
	 * we do not yet know whether the replacement is valid.
	 *
	 * If we incremented read immediately, we could accidentally
	 * include an unwanted element in our confirmed valid region.
	 *
	 * By leaving read in the same position, the next iteration
	 * will examine the replacement value.
	 *
	 * ------------------------------------------------------------
	 * EXAMPLE WALKTHROUGH
	 * ------------------------------------------------------------
	 *
	 * nums = [2, 5, 8, 2, 2]
	 * val = 2
	 *
	 * INITIALIZATION:
	 *
	 * read = 0
	 * write = 4
	 *
	 * ITERATION 1:
	 *
	 * nums[read] == 2
	 * Copy nums[write] into nums[read].
	 * The replacement is also 2.
	 * Decrement write, but do NOT increment read.
	 *
	 * nums = [2, 5, 8, 2, 2]
	 * read = 0
	 * write = 3
	 *
	 * ITERATION 2:
	 *
	 * The outer if statement checks nums[read] again.
	 * It is still 2!
	 *
	 * Copy nums[write] into nums[read].
	 * The replacement is also 2.
	 * Decrement write.
	 *
	 * nums = [2, 5, 8, 2, 2]
	 * read = 0
	 * write = 2
	 *
	 * ITERATION 3:
	 *
	 * nums[read] is still 2.
	 * Copy nums[write], which is now 8, into nums[read].
	 * Decrement write.
	 *
	 * nums = [8, 5, 8, 2, 2]
	 * read = 0
	 * write = 1
	 *
	 * ITERATION 4:
	 *
	 * The outer if statement checks nums[read] again.
	 * This time, nums[read] is 8, which is valid.
	 *
	 * Increment read.
	 *
	 * nums = [8, 5, 8, 2, 2]
	 * read = 1
	 * write = 1
	 *
	 * ITERATION 5:
	 *
	 * nums[read] is 5, which is valid.
	 * Increment read.
	 *
	 * nums = [8, 5, 8, 2, 2]
	 * read = 2
	 * write = 1
	 *
	 * LOOP TERMINATES:
	 *
	 * read > write
	 *
	 * Return read, which is 2.
	 *
	 * Valid portion: [8, 5]
	 * Physical array: [8, 5, 8, 2, 2]
	 *
	 * Remember that everything beyond the first k elements
	 * is irrelevant.
	 *
	 * ------------------------------------------------------------
	 * WHY DOES THIS STILL WORK?
	 * ------------------------------------------------------------
	 *
	 * Our loop invariant remains the same:
	 *
	 * [0, read):
	 *     Confirmed valid elements.
	 *
	 * [read, write]:
	 *     Unprocessed elements.
	 *
	 * (write, nums.length - 1]:
	 *     Discarded region.
	 *
	 * We only advance read when we have confirmed that the
	 * current element is valid.
	 *
	 * When we encounter an unwanted element, we replace it
	 * with the last unprocessed element and shrink the
	 * unprocessed region by decrementing write.
	 *
	 * Even if the replacement is also unwanted, we have still
	 * made progress because write has decreased.
	 *
	 * ------------------------------------------------------------
	 * TIME COMPLEXITY: O(n)
	 * ------------------------------------------------------------
	 *
	 * Every iteration either increments read or decrements write.
	 *
	 * The unprocessed region shrinks by exactly one element
	 * during each iteration.
	 *
	 * Even though we may examine the same index multiple times,
	 * we are not repeatedly traversing the entire array.
	 *
	 * Neither pointer reverses direction.
	 *
	 * Therefore, there are n iterations for an array of length n,
	 * and each iteration performs constant-time operations.
	 *
	 * Overall time complexity: O(n).
	 *
	 * ------------------------------------------------------------
	 * AUXILIARY SPACE COMPLEXITY: O(1)
	 * ------------------------------------------------------------
	 *
	 * We modify the original array in place.
	 *
	 * We only use two additional integer variables:
	 *
	 * - read
	 * - write
	 *
	 * No additional arrays, lists, or temporary swap variables
	 * are required.
	 *
	 * Overall auxiliary space complexity: O(1).
	 *
	 * ------------------------------------------------------------
	 * COMPARISON WITH MY INDEPENDENT SOLUTION
	 * ------------------------------------------------------------
	 *
	 * MY ORIGINAL SOLUTION:
	 *
	 * - Performs a full swap.
	 * - Validates the replacement before swapping.
	 * - Can move both pointers during the same iteration.
	 * - O(n) time and O(1) auxiliary space.
	 *
	 * MY OPTIMIZED SOLUTION:
	 *
	 * - Eliminates the unnecessary full swap.
	 * - Copies only valid replacement elements.
	 * - Validates the replacement before copying.
	 * - Can move both pointers during the same iteration.
	 * - Avoids unnecessary array writes when both elements
	 *   equal val.
	 * - O(n) time and O(1) auxiliary space.
	 *
	 * ALTERNATIVE SOLUTION:
	 *
	 * - Eliminates the nested if statement.
	 * - Copies replacement elements regardless of validity.
	 * - Validates the replacement during the next iteration.
	 * - Moves exactly one pointer per iteration.
	 * - May perform unnecessary array writes.
	 * - O(n) time and O(1) auxiliary space.
	 *
	 * The alternative solution is simpler to read and requires
	 * fewer branches, but it is not necessarily faster.
	 *
	 * My optimized solution is already asymptotically optimal.
	 * Neither solution has a better Big O complexity.
	 *
	 * ------------------------------------------------------------
	 * KEY TAKEAWAYS
	 * ------------------------------------------------------------
	 *
	 * 1. Simpler code does not necessarily mean faster code.
	 *
	 * 2. We do not need to preserve information that the problem
	 *    explicitly tells us is irrelevant.
	 *
	 * 3. Before introducing another condition, consider whether
	 *    an existing condition can perform the same validation.
	 *
	 * 4. Only advance a pointer when its responsibility has
	 *    been fulfilled.
	 *
	 * 5. Examining the same index multiple times does not
	 *    automatically make an algorithm O(n^2).
	 *    Consider the total movement of the pointers.
	 *
	 * ------------------------------------------------------------
	 * MEMORY CUE
	 * ------------------------------------------------------------
	 *
	 * Original approach: Validate, copy, advance.
	 *
	 * Alternative approach: Copy, recheck, advance if valid.
	 *
	 * Never advance read past an unconfirmed element.
	 *
	 * ============================================================
	 */
}
