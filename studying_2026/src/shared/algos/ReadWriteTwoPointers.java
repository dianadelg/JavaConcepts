package shared.algos;

public class ReadWriteTwoPointers {

//	Recognition cues:
//		- Modify an array in place.
//		- Remove or filter certain elements.
//		- Preserve the relative order of retained elements.
//		- Avoid allocating an additional array.
//		Core intuition: One pointer examines every element, while the other tracks where the next retained element belongs.

	
	/*
	 * READ 
	 * 	- The index of the element we are currently examining.
	 * 	- Advances after every element
	 * WRITE 
	 * 	- The next available position where an element we want to keep should go.
	 * 	- Only advances after keeping an element.
	 */
	public static void main(String[] args) {
		//given an array of n ints, return the number of even digits and modify the array to contain even numbers
		//at the front {so 1,2, 3, 4, 6 --> 2, 6, 4, 1, 4 (order does not matter)
		int[] arr = {2, 6, 3, 1, 4};
		System.out.println(twoPointers(arr));

	}

	public static int twoPointers(int[] nums) {
		int read = 0;
		int write = 0;

		while (read < nums.length) {
			if (nums[read] % 2 == 0) { //this condition -- we can make it change to accept any pattern
				//EX: only multiples of 7, only odd numbers, positive numbers, etc
				nums[write] = nums[read];
				write++;
			}
			read++;
		}

		return write;
	}
}

/*
 * Key takeaways:
 * Read examines all of the numbers in the list so will move regardless
 * Write only moves if something FITS THE CRITERIA -- hence why it moves when the if condition is true
 * 
 * Invariant: Everything before write contains the correctly retained elements.

	Complexity: O(n) time and O(1) auxiliary space, assuming the keep condition takes constant time.
	
	Common traps: Off-by-one errors, returning read instead of write, and advancing write when skipping an element.
*/