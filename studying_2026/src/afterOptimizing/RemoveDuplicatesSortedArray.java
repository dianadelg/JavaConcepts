package afterOptimizing;

public class RemoveDuplicatesSortedArray {
//	Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place 
//	such that each unique element appears only once. The relative order of the elements should be kept the same.
//
//	Consider the number of unique elements in nums to be k. After removing duplicates, return the number of unique elements k.
//
//	The first k elements of nums should contain the unique numbers in sorted order. The remaining elements beyond index 
//	k - 1 can be ignored.
	
//	Input: nums = [0,0,1,1,1,2,2,3,3,4]
//			Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
//			Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
//			It does not matter what you leave beyond the returned k (hence they are underscores).
	
    public static int removeDuplicates(int[] nums) {
        // Sorted array + in-place compaction -> read/write pointers.
        // LeetCode guarantees at least one element.
        // The first element is already retained at index 0.
        int read = 1;  // Next element to examine.
        int write = 1; // Next available position for a unique value.

        while (read < nums.length) {
            // Keep the current value only if it differs from the previous one.
            if (nums[read] != nums[read - 1]) {
                nums[write] = nums[read];
                write++;
            }
            // Always advance read, whether we keep or skip the element.
            read++;
        }
        return write; // Number of distinct elements.
    }

    public static void main(String[] args) {
        int[] test = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(test));
    }

    /*
     * ============================================================
     * REMOVE DUPLICATES FROM SORTED ARRAY
     * TWO POINTERS — NOTES / TAKEAWAYS / PATTERN
     * ============================================================
     *
     *
     * RECOGNITION
     * -----------
     * The problem gives:
     *
     *      - a SORTED array,
     *      - duplicates,
     *      - modification IN PLACE,
     *      - and asks for the number of unique elements.
     *
     * The keyword is:
     *
     *      SORTED
     *
     * Since the array is sorted, duplicate values are always
     * adjacent.
     *
     * Therefore:
     *
     *      Sorted array + in-place compaction
     *      -> Two Pointers
     *
     *
     * THE TWO POINTERS
     * ----------------
     * read = read pointer
     *
     *      Examines each remaining element, starting at index 1.
     *
     * write = write pointer
     *
     *      Points to where the NEXT unique value belongs.
     *
     *
     * MEMORY RULE
     * -----------
     *      read reads.
     *
     *      write writes.
     *
     *
     * WHY IS nums[write] ALWAYS THE CORRECT PLACE TO WRITE?
     * -------------------------------------------------
     * write is NOT just another pointer.
     *
     * write represents:
     *
     *      The number of unique values we've found so far.
     *
     * This is guaranteed by our invariant:
     *
     *      nums[0 ... write-1]
     *
     * already contains every unique value we've discovered,
     * packed together in sorted order.
     *
     * Since arrays are zero-indexed:
     *
     *      If write = 3,
     *
     * we've already found 3 unique values.
     *
     * Those values occupy indices:
     *
     *      0, 1, 2
     *
     * Therefore, the next unique value MUST belong at:
     *
     *      index 3
     *
     * which is exactly:
     *
     *      nums[write]
     *
     * After writing the new value:
     *
     *      nums[write] = nums[read];
     *
     * we increment:
     *
     *      write++;
     *
     * because we've now found one more unique value.
     *
     * Think of write as:
     *
     *      "The next available slot immediately after all of
     *       the unique values."
     *
     *
     * Example:
     *
     * Original:
     *
     *      [0,0,1,1,1,2,2,3,3,4]
     *
     * Initially:
     *
     *      write = 1
     *
     * Why?
     *
     * Because the first value (0) is automatically unique.
     *
     * We've already accepted:
     *
     *      [0]
     *
     * So the next unique value belongs immediately after it.
     *
     * When we discover 1:
     *
     *      nums[1] = 1
     *
     * Now:
     *
     *      [0,1,...]
     *
     * We've found 2 unique values, so:
     *
     *      write = 2
     *
     * The next unique value now belongs at index 2.
     *
     * Every time we discover a new unique value:
     *
     *      - write it into nums[write]
     *      - increment write
     *
     * write always stays one position past the last unique value.
     *
     *
     * WHY DOES write START AT 1?
     * ----------------------
     * The first element is automatically retained because there
     * is nothing before it to compare against.
     *
     * Therefore:
     *
     *      nums[0]
     *
     * is already in its correct position.
     *
     * So:
     *
     *      write = 1
     *
     * means the next unique value should be written at index 1.
     *
     *
     * WHY DOES read START AT 1?
     * ----------------------
     * Each element is compared with the element immediately
     * before it:
     *
     *      nums[read] != nums[read - 1]
     *
     * Therefore read must begin at index 1.
     *
     *
     * MAIN DECISION
     * -------------
     * Every iteration asks:
     *
     *      "Is nums[read] different from nums[read - 1]?"
     *
     * If NO:
     *
     *      Duplicate.
     *
     *      Skip it.
     *
     * If YES:
     *
     *      New unique value.
     *
     *      Copy it to nums[write].
     *
     *      Increment write.
     *
     *
     * CORE LOGIC
     * ----------
     *
     *      if (nums[read] != nums[read - 1]) {
     *          nums[write] = nums[read];
     *          write++;
     *      }
     *
     *
     * WHY COMPARE WITH nums[read - 1]?
     * -----------------------------
     * Since the array is sorted, equal values are grouped
     * together.
     *
     * Example:
     *
     *      [0,0,1,1,1,2]
     *
     * A value is new exactly when it differs from the value
     * immediately before it.
     *
     * Example:
     *
     *      0 == 0 -> duplicate
     *      1 != 0 -> new value
     *      1 == 1 -> duplicate
     *      2 != 1 -> new value
     *
     *
     * WHY COMPARING WITH THE PREVIOUS INDEX IS SAFE
     * --------------------------------------------
     * write never moves ahead of read. A copy either writes
     * to the current index or to an earlier index.
     * Therefore, when read advances, its previous index
     * still holds the original value from the last iteration.
     * The next available slot is not literally empty; its
     * existing value can be overwritten when we retain a value.
     *
     * WHAT nums[write] = nums[read] DOES
     * ---------------------------
     * It copies the newly discovered unique value into the
     * next available position at the front of the array.
     *
     * It does NOT delete values.
     *
     * It simply overwrites positions that are no longer
     * important.
     *
     * Example:
     *
     * Original:
     *
     *      [0,0,1,1,1,2]
     *
     * After writing 1:
     *
     *      [0,1,1,1,1,2]
     *
     * After writing 2:
     *
     *      [0,1,2,1,1,2]
     *
     * Only the first write positions matter.
     *
     *
     * IMPORTANT: VALUES VS INDICES
     * ----------------------------
     * nums[read] is a VALUE.
     *
     * read is an INDEX.
     *
     * nums[write] is a VALUE stored at index write.
     *
     * write is an INDEX.
     *
     * Never do:
     *
     *      current++;
     *
     * thinking you're moving through the array.
     *
     * That changes the VALUE.
     *
     * To move through the array:
     *
     *      read++
     *
     * changes the INDEX.
     *
     *
     * INVARIANT
     * ---------
     * At the start of every iteration:
     *
     *      nums[0 ... write - 1]
     *
     * contains every unique value we've found so far,
     * packed together in sorted order with no gaps.
     *
     * write equals the number of unique values found so far.
     *
     * Because arrays are zero-indexed,
     *
     *      write
     *
     * is also the next available position immediately after
     * the compacted unique values.
     *
     * Therefore, whenever we discover a new unique value,
     * it MUST be written into nums[write].
     *
     *
     * WHY RETURN write?
     * -------------
     * write represents BOTH:
     *
     *      1. the number of unique values found
     *
     *      2. the next available write position
     *
     * If:
     *
     *      write = 5
     *
     * then the meaningful part of the array is:
     *
     *      nums[0 ... 4]
     *
     * Everything after that can be ignored.
     *
     *
     * PLAIN-ENGLISH ALGORITHM
     * -----------------------
     * 1. Accept the first value as unique.
     *
     * 2. Set read = 1 and write = 1.
     *
     * 3. Read every remaining value using read.
     *
     * 4. Compare nums[read] with nums[read-1].
     *
     * 5. If they're equal:
     *
     *      Skip it.
     *
     * 6. If they're different:
     *
     *      Copy nums[read] into nums[write].
     *
     *      Increment write.
     *
     * 7. Advance read after every iteration until the end.
     *
     * 8. Return write.
     *
     *
     * TRACE
     * -----
     * Input:
     *
     *      [0,0,1,1,1,2,2,3,3,4]
     *
     * Start:
     *
     *      read = 1, write = 1
     *
     * read = 1:
     *
     *      0 == 0
     *
     *      Duplicate.
     *
     *      Skip.
     *
     * read = 2:
     *
     *      1 != 0
     *
     *      nums[1] = 1
     *
     *      write = 2
     *
     * read = 3:
     *
     *      1 == 1
     *
     *      Skip.
     *
     * read = 4:
     *
     *      1 == 1
     *
     *      Skip.
     *
     * read = 5:
     *
     *      2 != 1
     *
     *      nums[2] = 2
     *
     *      write = 3
     *
     * Continue for 3 and 4.
     *
     * Final meaningful portion:
     *
     *      [0,1,2,3,4]
     *
     * Return:
     *
     *      5
     *
     *
     * EVERY-ITERATION DECISION
     * ------------------------
     * The question this algorithm asks every iteration is:
     *
     *      "Is this a NEW value?"
     *
     * If YES:
     *
     *      Write it.
     *
     * If NO:
     *
     *      Skip it.
     *
     *
     * GENERAL PATTERN
     * ---------------
     * This is a READ / WRITE Two Pointer pattern.
     *
     * One pointer explores every element.
     *
     * The other pointer builds the final answer.
     *
     * Use this pattern whenever:
     *
     *      - modifying an array in place,
     *      - filtering values,
     *      - removing values,
     *      - preserving order,
     *      - compacting valid elements toward the front.
     *
     * Generic template:
     *
     *      int write = 0;
     *
     *      for (int read = 0; read < nums.length; read++) {
     *
     *          if (shouldKeep(nums[read])) {
     *
     *              nums[write] = nums[read];
     *
     *              write++;
     *          }
     *      }
     *
     * In this problem:
     *
     *      shouldKeep(...)
     *
     * means:
     *
     *      nums[read] != nums[read - 1]
     *
     *
     * RELATED PROBLEMS
     * ----------------
     * This same read/write pattern appears in:
     *
     *      - Move Zeroes
     *      - Remove Element
     *      - Remove Duplicates II
     *      - Filtering arrays in place
     *      - Compacting valid values
     *
     *
     * RUNTIME
     * -------
     * read visits every element after index 0 exactly once.
     *
     * Every operation inside the loop is O(1).
     *
     * Time:
     *
     *      O(n)
     *
     *
     * SPACE
     * -----
     * Only a few integer variables are used.
     *
     * No extra data structures are created.
     *
     * Space:
     *
     *      O(1)
     *
     *
     * CLEAN TEMPLATE
     * --------------
     *
     * int read = 1;
     * int write = 1;
     *
     * while (read < nums.length) {
     *     if (nums[read] != nums[read - 1]) {
     *         nums[write] = nums[read];
     *         write++;
     *     }
     *     read++;
     * }
     *
     * return write;
     *
     *
     * FINAL MEMORY PHRASE
     * -------------------
     *      Sorted means duplicates are adjacent.
     *
     *      read examines every remaining value.
     *
     *      write is the next available slot after all unique values.
     *
     *      Copy only NEW values.
     */
    
    
}
