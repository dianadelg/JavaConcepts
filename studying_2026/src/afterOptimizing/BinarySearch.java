package afterOptimizing;

public class BinarySearch {

    /*
     * LEETCODE #704 - Binary Search
     *
     * PROBLEM:
     * Given an array of integers nums sorted in ascending order
     * and an integer target, return the index of target if it
     * exists. Otherwise, return -1.
     *
     * BRUTE FORCE APPROACH:
     * Perform a linear scan of the array until we find the target.
     * Time: O(n)
     * Space: O(1)
     *
     * OPTIMIZED APPROACH: BINARY SEARCH
     *
     * PATTERN RECOGNITION:
     * - Searching for a target in a sorted array.
     * - Able to eliminate half of the remaining search space
     *   based on a comparison.
     * - Required O(log n) runtime.
     *
     * WHY BINARY SEARCH WORKS:
     * Because the array is sorted, we can compare the target
     * against the midpoint and eliminate half of the remaining
     * search space with each unsuccessful iteration.
     *
     * ALGORITHM:
     * 1. Initialize left and right boundaries.
     * 2. While left <= right:
     *    a. Calculate the midpoint of the remaining search space.
     *    b. If the midpoint value equals target, return its index.
     *    c. If the midpoint value is smaller than target,
     *       eliminate the midpoint and everything to its left.
     *    d. If the midpoint value is larger than target,
     *       eliminate the midpoint and everything to its right.
     * 3. Return -1 if the search space is exhausted.
     *
     * MENTAL SEQUENCE:
     * Initialize -> Calculate -> Compare -> Eliminate
     * -> Repeat -> Return
     *
     * WHY DO WE USE l <= r INSTEAD OF l < r?
     * Our search boundaries are inclusive.
     *
     * l < r:  Multiple elements remain.
     * l == r: Exactly one element remains.
     * l > r:  No elements remain.
     *
     * When the pointers are equal, there is still one element
     * left to examine. The search space is only empty when
     * the left pointer exceeds the right pointer.
     *
     * WHY DO WE USE mid + 1 AND mid - 1?
     * Every unsuccessful iteration must shrink the search space.
     *
     * Once we examine the midpoint and determine that it is
     * not the target, we can safely exclude it.
     *
     * Using l = mid or r = mid can cause an infinite loop
     * because the boundaries may stop changing.
     *
     * Example:
     * l = 4, r = 5
     * mid = (4 + 5) / 2 = 4 (integer division)
     *
     * If we assign l = mid, l remains 4 and the search
     * space never shrinks.
     *
     * WHY USE l + (r - l) / 2?
     * This calculates the midpoint without risking integer
     * overflow from adding two potentially large indices.
     *
     * WHY USE WHILE INSTEAD OF DO-WHILE?
     * A do-while executes at least once, even if the array
     * is empty. A while loop checks whether a valid search
     * space exists before accessing the array.
     *
     * COMMON TRAPS:
     * - Using mid instead of mid + 1 or mid - 1.
     * - Using l < r and skipping the last remaining element.
     * - Forgetting to recalculate mid during each iteration.
     * - Calculating mid using the original array length
     *   instead of the current search boundaries.
     * - Applying standard binary search to an unsorted array.
     *
     * EDGE CASES:
     * - Target does not exist.
     * - Target is smaller than every element.
     * - Target is larger than every element.
     * - Single-element array (target found or not found).
     * - Target is at the beginning or end of the array.
     * - Empty array (outside this problem's constraints,
     *   but supported by this implementation).
     *
     * NOTE ON DUPLICATES:
     * This problem guarantees unique integers.
     * If duplicates were allowed, standard binary search
     * could return any matching index, not necessarily
     * the first or last occurrence.
     *
     * TIME COMPLEXITY: O(log n)
     * We eliminate approximately half of the remaining
     * search space with each unsuccessful iteration.
     *
     * Example:
     * 64 -> 32 -> 16 -> 8 -> 4 -> 2 -> 1
     *
     * SPACE COMPLEXITY: O(1)
     * We only maintain a constant number of variables
     * (l, r, and mid), regardless of the input size.
     * No additional data structures or recursion are used.
     */

    public static int binarySearch(int[] nums, int target) {

        // 1. Initialize inclusive search boundaries
        int l = 0;
        int r = nums.length - 1;

        // 2. Continue while there are elements left to examine
        while (l <= r) {

            // 3. Calculate midpoint (overflow-safe)
            int mid = l + (r - l) / 2;

            // 4. Target found
            if (nums[mid] == target) {
                return mid;
            }

            // 5. Target is larger: search the right half
            if (nums[mid] < target) {
                l = mid + 1;
            } else {
                // Target is smaller: search the left half
                r = mid - 1;
            }
        }

        // 6. Search space exhausted, target not found
        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {-1, 0, 3, 5, 9, 12};

        // Target exists
        System.out.println(binarySearch(nums, 9)); // 4

        // Target larger than every element
        System.out.println(binarySearch(nums, 20)); // -1

        // Single element, target exists
        System.out.println(binarySearch(new int[]{3}, 3)); // 0

        // Target at right boundary
        int[] nums4 = {1, 3, 5, 7, 8, 9, 10};
        System.out.println(binarySearch(nums4, 10)); // 6

        // Target at left boundary
        System.out.println(binarySearch(nums, -1)); // 0

        // Target within range but does not exist
        System.out.println(binarySearch(nums, 4)); // -1

        // Single element, target does not exist
        System.out.println(binarySearch(new int[]{3}, 7)); // -1

        // Target smaller than every element
        System.out.println(binarySearch(nums, -5)); // -1

        // Empty array
        System.out.println(binarySearch(new int[]{}, 3)); // -1
    }
}
