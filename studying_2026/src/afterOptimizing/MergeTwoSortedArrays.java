
package afterOptimizing;

public class MergeTwoSortedArrays {

    /*
     * LEETCODE #88 - Merge Sorted Array
     *
     * Pattern: Two Pointers (Read/Write - Backwards Merge)
     *
     * You are given two integer arrays nums1 and nums2, sorted in
     * non-decreasing order, and two integers m and n, representing
     * the number of elements in nums1 and nums2 respectively.
     *
     * Merge nums1 and nums2 into a single array sorted in
     * non-decreasing order.
     *
     * The final sorted array should not be returned by the function,
     * but instead be stored inside the array nums1.
     *
     * To accommodate this, nums1 has a length of m + n, where the
     * first m elements denote the elements that should be merged,
     * and the last n elements are set to 0 and should be ignored.
     *
     * nums2 has a length of n.
     */

    // Example:
    // nums1 = [1, 2, 4, 7, 0, 0, 0, 0];
    // nums2 = [2, 3, 6, 8];

    /*
     * PATTERN RECOGNITION:
     *
     * Sorted input is a major clue that we can exploit the ordering
     * instead of sorting again.
     *
     * The trick with Merge Sorted Array is that we have to modify
     * nums1 without overwriting values we haven't processed yet.
     *
     * So we will merge from RIGHT TO LEFT.
     *
     * Since both arrays are sorted, the largest remaining value
     * in each array will be at its respective read pointer.
     *
     * We compare these values and place the larger one at the
     * end of nums1, working our way backwards.
     */

    public static void merge(int[] nums1, int m, int[] nums2, int n) {

        // read1: index of the last unprocessed original value in nums1
        int read1 = m - 1;

        // read2: index of the last unprocessed value in nums2
        int read2 = n - 1;

        // write: next available position to write into nums1
        int write = nums1.length - 1;

        /*
         * WHY THESE STARTING POSITIONS?
         *
         * read1 starts at m - 1, NOT nums1.length - 1,
         * because the last n positions are reserved space.
         *
         * read2 starts at n - 1 because all n elements
         * in nums2 are meaningful values.
         *
         * write starts at nums1.length - 1 because we want
         * to fill nums1 from the very end.
         *
         * We use m and n to determine which elements are valid.
         * We do NOT rely on the presence of zeros, because zero
         * can also be a legitimate value in either array.
         */

        /*
         * FIRST LOOP: COMPARE AND MERGE
         *
         * We want to compare the values backwards.
         * The largest values will be stored at the end of nums1.
         *
         * Both read pointers must be >= 0 because we need
         * a valid element from BOTH arrays to make a comparison.
         *
         * Once either read pointer becomes -1, that array
         * has no remaining unprocessed elements.
         */

        while (read1 >= 0 && read2 >= 0) {

            // Compare the largest remaining values in both arrays.

            if (nums2[read2] > nums1[read1]) {

                // nums2 contains the larger value.
                // Copy it into the next available write position.
                nums1[write] = nums2[read2];

                // Move read2 left because we processed its value.
                read2--;

            } else {

                // nums1 contains the larger value,
                // OR the two values are equal.
                // We can handle both situations the same way.
                nums1[write] = nums1[read1];

                // Move read1 left because we processed its value.
                read1--;
            }

            // Regardless of which array we copied from,
            // we filled one position in nums1.
            // Move write left to the next available position.
            write--;
        }

        /*
         * SECOND LOOP: HANDLE LEFTOVER ELEMENTS
         *
         * If we get something like:
         *
         * nums1 = [11, 12, 13, 0, 0, 0]
         * nums2 = [1, 2, 3]
         *
         * After the first loop, we would have:
         *
         * nums1 = [11, 12, 13, 11, 12, 13]
         * nums2 = [1, 2, 3]
         *
         * read1 = -1
         * read2 = 2
         * write = 2
         *
         * The pointer looking at nums2 did not move because
         * every original value in nums1 was larger.
         *
         * Here's the trick:
         * WE ONLY CARE WHETHER NUMS2 HAS LEFTOVERS.
         *
         * nums1 is both an input array AND our final destination.
         * nums2 is an input array only.
         *
         * All of its values must be transferred into nums1.
         *
         * We aren't ignoring read1 because it's unimportant.
         * We're ignoring it because, once the main loop ends,
         * any remaining original nums1 values are already
         * where they belong.
         */

        while (read2 >= 0) {

            // Copy the remaining value from nums2 into nums1.
            nums1[write] = nums2[read2];

            // Move read2 to the next unprocessed value.
            read2--;

            // Move write to the next available position.
            write--;
        }

        /*
         * WHY DO WE ONLY CHECK READ2?
         *
         * We could technically write:
         *
         * while (read1 < 0 && read2 >= 0)
         *
         * However, checking read1 is redundant.
         *
         * We already exited the first loop, which means
         * at least one array has been exhausted.
         *
         * If read2 >= 0:
         * nums2 still has elements that must be transferred.
         *
         * If read2 == -1:
         * All nums2 elements have been transferred.
         * Any remaining nums1 elements are already in place.
         *
         * This is not a special rule about nums2 always
         * being more important.
         *
         * It's because nums1 is the destination array.
         *
         * If the problem instead asked us to merge everything
         * into nums2, with reserved space in nums2,
         * we'd reverse the logic.
         */
    }

    /*
     * TIME COMPLEXITY: O(m + n)
     *
     * AUXILIARY SPACE COMPLEXITY: O(1)
     */

    public static void main(String[] args) {

        int[] nums1 = { 1, 2, 4, 7, 0, 0, 0, 0 };
        int[] nums2 = { 2, 3, 6, 8 };

        merge(nums1, 4, nums2, 4);

        for (int num : nums1) {
            System.out.print(num + " ");
        }

        // Expected output:
        // 1 2 2 3 4 6 7 8
    }

    /*
     * VISUALIZING LEFTOVER ELEMENTS
     *
     * Why do we need to copy all remaining nums2 elements into
     * nums1 if nums1 runs out, but if nums2 runs out,
     * we do nothing?
     *
     * -------------------------------------------------------
     * SCENARIO 1: NUMS1 RUNS OUT FIRST
     * -------------------------------------------------------
     *
     * Consider:
     *
     * nums1 = [7, 8, 9, 0, 0, 0]
     * nums2 = [1, 2, 3]
     *
     * Initial state:
     *
     * read1 = 2 (value 9)
     * read2 = 2 (value 3)
     * write = 5
     *
     * Iteration 1: Copy 9 from nums1.
     * nums1 = [7, 8, 9, 0, 0, 9]
     *
     * Iteration 2: Copy 8 from nums1.
     * nums1 = [7, 8, 9, 0, 8, 9]
     *
     * Iteration 3: Copy 7 from nums1.
     * nums1 = [7, 8, 9, 7, 8, 9]
     *
     * read1 = -1
     * read2 = 2
     * write = 2
     *
     * Using this algorithm, nums1 would run out and then
     * we'd have [7, 8, 9, 7, 8, 9] and none of the nums2
     * elements would have been transferred!
     *
     * Therefore, we need the second loop.
     *
     * Copy 3: [7, 8, 3, 7, 8, 9]
     * Copy 2: [7, 2, 3, 7, 8, 9]
     * Copy 1: [1, 2, 3, 7, 8, 9]
     *
     * Now read2 = -1, and the merge is complete.
     *
     * -------------------------------------------------------
     * SCENARIO 2: NUMS2 RUNS OUT FIRST
     * -------------------------------------------------------
     *
     * However, if it was reversed:
     *
     * nums1 = [1, 2, 3, 0, 0, 0]
     * nums2 = [7, 8, 9]
     *
     * Initial state:
     *
     * read1 = 2 (value 3)
     * read2 = 2 (value 9)
     * write = 5
     *
     * Iteration 1: Copy 9 from nums2.
     * nums1 = [1, 2, 3, 0, 0, 9]
     *
     * Iteration 2: Copy 8 from nums2.
     * nums1 = [1, 2, 3, 0, 8, 9]
     *
     * Iteration 3: Copy 7 from nums2.
     * nums1 = [1, 2, 3, 7, 8, 9]
     *
     * read1 = 2
     * read2 = -1
     * write = 2
     *
     * We would get [1, 2, 3, 7, 8, 9] by the time nums2
     * runs out, and it's already in order!
     *
     * The remaining nums1 elements are:
     *
     * 1. Already sorted relative to each other.
     * 2. Less than or equal to the finalized elements.
     * 3. Already physically located in their correct positions.
     *
     * If we continued copying, we would literally be doing:
     *
     * nums1[2] = nums1[2];
     * nums1[1] = nums1[1];
     * nums1[0] = nums1[0];
     *
     * Completely unnecessary!
     *
     * -------------------------------------------------------
     * KEY TAKEAWAY
     * -------------------------------------------------------
     *
     * Don't think about which array runs out.
     * Think about where the remaining numbers live.
     *
     * Leftover nums1 elements? Already home.
     * Leftover nums2 elements? Still need to be brought home.
     */

    /*
     * COMMON IMPLEMENTATION TRAPS
     *
     * 1. Starting read1 at nums1.length - 1 instead of m - 1.
     *    This would cause us to examine reserved space.
     *
     * 2. Using the wrong read pointer during the comparison.
     *    nums1 uses read1.
     *    nums2 uses read2.
     *    These pointers move independently!
     *
     * 3. Forgetting to decrement write in the second loop.
     *    This would repeatedly overwrite the same position.
     *
     * 4. Checking the value instead of the pointer.
     *    read2 >= 0 checks whether the index is valid.
     *    nums2[read2] >= 0 checks whether the value is positive
     *    or zero. These are completely different things!
     *
     * 5. Forgetting to handle remaining nums2 elements.
     *    The first loop stops as soon as either array is
     *    exhausted, not necessarily when the merge is complete.
     */
    
    /*
     * TIME COMPLEXITY: O(m + n)
     *
     * m = number of original elements in nums1
     * n = number of elements in nums2
     *
     * In the worst case, we must process all m elements
     * from nums1 and all n elements from nums2.
     *
     * Each iteration processes one element and decrements
     * its corresponding read pointer.
     *
     * Even though we have two while loops, we never reset
     * our pointers or reprocess elements.
     *
     * The second loop simply continues processing any
     * remaining elements from nums2.
     *
     * Therefore, we perform at most m + n iterations
     * across both loops combined.
     *
     * Worst-case runtime: O(m + n)
     *
     *
     * AUXILIARY SPACE COMPLEXITY: O(1)
     *
     * We are modifying nums1 in place, taking advantage
     * of the reserved space at the end of the array.
     *
     * We do not allocate another array or any additional
     * data structures to store the merged elements.
     *
     * We only use three integer variables:
     * - read1
     * - read2
     * - write
     *
     * Regardless of how large the input arrays become,
     * the amount of additional memory we use stays constant.
     *
     * Therefore, auxiliary space complexity is O(1).
     */
}
