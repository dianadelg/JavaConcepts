package afterOptimizing;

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

	// OPTIMIZED: Follow up: Could you minimize the total number of operations done?

	public static void main(String[] args) {
		int[] nums = { 0, 1, 2, 0, 4 };
		moveZeroes(nums);
	}

	public static void moveZeroes(int[] nums) {

		int read = 0;
		int write = 0;

		while (read < nums.length) {
			if (nums[read] != 0) {
				if (nums[read] != nums[write]) {
					nums[write] = nums[read];
					nums[read] = 0;
				}
				write++;
			}
			read++;
		}

	}
}

/*
 * OPTIMIZATION SUMMARY - MOVE ZEROES (#283)
 * =========================================
 *
 * PATTERN: Two Pointers - Forward Read/Write
 *
 * 1. CHANGE IN STRATEGY FROM BRUTE FORCE --------------------------------------
 * Our original brute-force idea was to move each zero to the end of the array
 * by repeatedly swapping adjacent elements.
 *
 * This would result in O(n^2) time complexity because each zero could require
 * traversing a large portion of the array.
 *
 * Instead of asking: "How can we move all zeroes to the end?"
 *
 * We asked: "How can we move all nonzero elements to the front?"
 *
 * This allowed us to reuse our forward read/write pattern while preserving the
 * relative order of the nonzero elements.
 *
 *
 * 2. POINTER RESPONSIBILITIES --------------------------- READ: - Represents
 * the index of the element currently being examined. - Advances during every
 * iteration.
 *
 * WRITE: - Represents the next available position for a nonzero element. -
 * Advances whenever a nonzero element is encountered, regardless of whether
 * that element physically moves.
 *
 * Both pointers start at index 0.
 *
 *
 * 3. ORIGINAL IMPLEMENTATION (BEFORE OPTIMIZING)
 * ---------------------------------------------
 *
 * if (nums[read] != 0) { nums[write] = nums[read];
 *
 * if (read != write) { nums[read] = 0; }
 *
 * write++; } read++;
 *
 * This implementation is CORRECT.
 *
 * However, we always copy a nonzero element into nums[write], even when read
 * and write are at the same index.
 *
 * Example: [1, 2, 3]
 *
 * read = 0, write = 0 nums[write] = nums[read] nums[0] = nums[0]
 *
 * We are assigning an element to itself, which is unnecessary.
 *
 * Since the element is already in its correct position, we do not need to
 * modify the array at all.
 *
 *
 * 4. OPTIMIZED IMPLEMENTATION ---------------------------
 *
 * if (nums[read] != 0) { if (read != write) { nums[write] = nums[read];
 * nums[read] = 0; } write++; } read++;
 *
 * We moved BOTH array assignments inside the read != write condition because
 * copying a nonzero element and clearing its original position are part of the
 * same logical operation.
 *
 * We only need to perform these operations when the element actually needs to
 * change positions.
 *
 * If read == write: - The nonzero element is already in its correct position. -
 * No array assignments are necessary. - Both pointers still advance.
 *
 * If read != write: - The nonzero element needs to move. - Copy the element
 * into nums[write]. - Replace its original position with zero. - Both pointers
 * advance.
 *
 * If nums[read] == 0: - No array assignments are necessary. - Only read
 * advances.
 *
 *
 * 5. IMPORTANT DISTINCTION: VALUES VS. INDICES
 * -------------------------------------------- During optimization, we
 * considered using:
 *
 * nums[read] != nums[write]
 *
 * instead of:
 *
 * read != write
 *
 * These conditions are NOT generally interchangeable.
 *
 * nums[read] != nums[write] compares VALUES. read != write compares POSITIONS.
 *
 * Example:
 *
 * nums = [5, 8, 5] read = 2 write = 0
 *
 * read != write: 2 != 0 -> true
 *
 * nums[read] != nums[write]: 5 != 5 -> false
 *
 * Two different indices can contain the same value.
 *
 * However, two pointers at the SAME index must refer to the same value because
 * they access the same array element.
 *
 *
 * 6. WHY BOTH CONDITIONS WORK IN THIS PARTICULAR ALGORITHM
 * -------------------------------------------------------- Our algorithm
 * maintains an important INVARIANT.
 *
 * An invariant is a property that remains true throughout the execution of an
 * algorithm.
 *
 * At the beginning of each iteration:
 *
 * - Everything before write consists of retained nonzero elements in their
 * correct relative order.
 *
 * - Everything from write up to (but not including) read consists of zeroes.
 *
 * - Everything from read onward has not yet been examined.
 *
 * Therefore, whenever read is ahead of write, nums[write] must contain zero.
 *
 * This is because: - We skip zeroes without advancing write. - Whenever we move
 * a nonzero element forward, we replace its original position with zero.
 *
 * Since we are already inside the nums[read] != 0 condition, there are only two
 * possible scenarios:
 *
 * SCENARIO A: read == write
 *
 * Both pointers refer to the same nonzero element.
 *
 * read != write -> false nums[read] != nums[write] -> false
 *
 * SCENARIO B: read != write
 *
 * read points to a nonzero element. write points to a zero.
 *
 * read != write -> true nums[read] != nums[write] -> true
 *
 * Therefore, either condition would work as the inner movement condition in
 * this specific implementation.
 *
 * We prefer read != write because it: - More directly expresses our intention.
 * - Avoids additional array accesses. - Is easier to read and reason about.
 *
 *
 * 7. RETAINING AN ELEMENT VS. MOVING AN ELEMENT
 * -------------------------------------------- This was an important
 * distinction during optimization.
 *
 * The outer condition answers:
 *
 * "Should we KEEP this element?"
 *
 * if (nums[read] != 0)
 *
 * The inner condition answers:
 *
 * "Does this element actually need to MOVE?"
 *
 * if (read != write)
 *
 * These are two separate decisions.
 *
 * write++ must remain INSIDE the outer condition but OUTSIDE the inner
 * condition.
 *
 * Why?
 *
 * Because write advances whenever we retain a nonzero element, NOT only when we
 * physically move one.
 *
 * Example: [1, 1, 0]
 *
 * Both 1s are already in their correct positions.
 *
 * We still need to advance write for both of them. Otherwise, write would
 * incorrectly point to a position containing an element that has already been
 * retained.
 *
 * read++ remains outside both conditions because every element must be
 * examined, regardless of its value.
 *
 *
 * 8. COMMON TRAPS / MISTAKES I ENCOUNTERED
 * ---------------------------------------
 *
 * MISTAKE #1: Always clearing nums[read] after copying.
 *
 * nums[write] = nums[read]; nums[read] = 0;
 *
 * If read == write, we overwrite the nonzero element with zero and permanently
 * lose it.
 *
 *
 * MISTAKE #2: Combining the retention and movement conditions.
 *
 * if (nums[read] != 0 && nums[read] != nums[write])
 *
 * This incorrectly prevents write from advancing when a nonzero element is
 * already in its correct position.
 *
 * Keeping an element and moving an element are two separate decisions!
 *
 *
 * MISTAKE #3: Copying only when the values are equal.
 *
 * if (nums[read] == nums[write])
 *
 * This is the opposite of what we intended.
 *
 * If the values are already equal, copying is unnecessary. If they are
 * different, we may need to move the element.
 *
 *
 * MISTAKE #4: Treating copying and clearing as unrelated operations.
 *
 * We should not clear the original position without ensuring the nonzero
 * element has been retained.
 *
 * Combining both assignments under read != write makes this relationship much
 * clearer.
 *
 *
 * MISTAKE #5: Assuming that two different indices must contain different
 * values.
 *
 * This is NOT generally true.
 *
 * It only works as an equivalent comparison here because of the invariant
 * maintained by our specific algorithm.
 *
 *
 * 9. TIME COMPLEXITY ------------------ Original adjacent-swap brute-force
 * idea: O(n^2)
 *
 * BeforeOptimizing implementation: O(n) AfterOptimizing implementation: O(n)
 *
 * Both read/write implementations traverse the array once.
 *
 * read advances during every iteration, and each iteration performs a constant
 * amount of work.
 *
 * Therefore, the total time complexity is O(n).
 *
 * Our final optimization does NOT change the Big O. Instead, it improves
 * constant-factor efficiency by eliminating unnecessary array writes.
 *
 * Example: [1, 2, 3, 4, 5]
 *
 * Before optimizing: - 5 iterations - 5 unnecessary array assignments
 *
 * After optimizing: - 5 iterations - 0 array assignments
 *
 * Both are O(n), but the optimized version performs fewer operations.
 *
 *
 * 10. AUXILIARY SPACE COMPLEXITY ------------------------------
 * BeforeOptimizing implementation: O(1) AfterOptimizing implementation: O(1)
 *
 * Both implementations modify the original array in place.
 *
 * We only use two integer variables, read and write, regardless of the size of
 * the input array.
 *
 * We do not create an additional array or collection.
 *
 * NOTE: The print loop in our local testing implementation is an additional
 * O(n) traversal for displaying the result. It is not required by the Move
 * Zeroes algorithm. Even with this loop, the overall time complexity remains
 * O(n).
 *
 *
 * 11. PATTERN RECOGNITION CUES --------------------------- - Modify an array in
 * place. - Preserve the relative order of retained elements. - Move elements
 * satisfying a condition to the front. - Avoid repeatedly shifting elements. -
 * Avoid allocating another array.
 *
 * These are strong indicators of the forward read/write two-pointer pattern.
 *
 *
 * 12. MEMORY CUES --------------- "Instead of moving unwanted elements to the
 * end, move wanted elements to the front."
 *
 * "Compare values when making decisions about contents. Compare indices when
 * making decisions about positions."
 *
 * "WRITE advances when we KEEP an element, not necessarily when we MOVE an
 * element."
 *
 * "Same position? No movement necessary."
 *
 *
 * FINAL COMPLEXITY: Time: O(n) Space: O(1) auxiliary
 *
 */
