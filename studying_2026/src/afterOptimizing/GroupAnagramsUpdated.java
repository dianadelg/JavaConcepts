package afterOptimizing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagramsUpdated {
	public static void main(String[] args) {

		// Test Case 1: Standard mixed anagrams
		String[] test1 = { "eat", "tea", "tan", "ate", "nat", "bat" };
		System.out.println("Test 1: " + groupAnagrams(test1));

		// Test Case 2: Single character
		String[] test2 = { "a" };
		System.out.println("Test 2: " + groupAnagrams(test2));

		// Test Case 3: No anagrams present
		String[] test3 = { "dog", "cat", "bird" };
		System.out.println("Test 3: " + groupAnagrams(test3));
	}

	public static List<List<String>> groupAnagrams(String[] strs) {
		Map<String, List<String>> map = new HashMap<>();

		for (String word : strs) {

			// TODO: Initialize frequency array
			int[] frequency = new int[26];

			// TODO: Count character frequencies
			for (int i = 0; i < word.length(); i++) {
				frequency[word.charAt(i) - 'a'] += 1;
			}

			// TODO: Generate String key
			String key = Arrays.toString(frequency);

			map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
		}

		return new ArrayList<>(map.values());
	}
	
	/*
	 * PATTERN: HashMap Grouping with Canonical Keys
	 *
	 * RECOGNITION CUES:
	 * - Group elements that share a common characteristic.
	 * - Different inputs should belong to the same group.
	 * - Repeatedly comparing every pair would be expensive.
	 * - Output requires collections of grouped elements.
	 *
	 * STRATEGY:
	 * 1. Generate a consistent key for each element.
	 * 2. Use a HashMap where:
	 *      Key   = shared characteristic/signature
	 *      Value = list of original elements
	 * 3. Create or retrieve the corresponding group.
	 * 4. Append the original element to that group.
	 * 5. Return the collection of groups.
	 *
	 * REUSABLE TEMPLATE:
	 * Map<String, List<String>> map = new HashMap<>();
	 *
	 * for (String word : strs) {
	 *     String key = ...; // Generate canonical key
	 *     map.computeIfAbsent(key, k -> new ArrayList<>())
	 *        .add(word);
	 * }
	 *
	 * return new ArrayList<>(map.values());
	 *
	 * GROUP ANAGRAMS VARIATIONS:
	 *
	 * 1. Sorted key:
	 *    char[] chars = word.toCharArray();
	 *    Arrays.sort(chars);
	 *    String key = new String(chars);
	 *
	 *    Time: O(nk log k)
	 *    Space: O(nk)
	 *
	 * 2. Frequency key (fixed lowercase alphabet):
	 *    int[] frequency = new int[26];
	 *
	 *    for (int i = 0; i < word.length(); i++) {
	 *        frequency[word.charAt(i) - 'a']++;
	 *    }
	 *
	 *    String key = Arrays.toString(frequency);
	 *
	 *    Time: O(nk)
	 *    Space: O(n) under given constraints
	 *
	 * n = number of words
	 * k = maximum word length (assumed at least 1 for
	 *     the simplified complexity notation)
	 *
	 * COMMON TRAPS:
	 * - Using an int[] directly as a content-based key.
	 * - Using array.toString() instead of Arrays.toString().
	 * - Forgetting to reset frequencies for each word.
	 * - Using a Set when duplicates must be preserved.
	 * - Assuming HashMap guarantees iteration order.
	 * - Assuming nested loops always mean O(n^2).
	 *
	 * MEMORY CUE:
	 * Don't compare every element to every other element.
	 * Give equivalent elements the same key and group them.
	 */
}
