package beforeOptimizing;

public class LongestRepeatingCharacterReplacement {

//	You are given a string s and an integer k. You can 
//	choose any character of the string and change it to 
//	any other uppercase English character. You can perform 
//	this operation at most k times.
//
//	Return the length of the longest substring containing 
//	the same letter you can get after performing the above 
//	operations.
	
	public static void main(String[] args) {
		String s = "ABAB";
		int k = 2;
		//output 4
		System.out.println(characterReplacement("ABAB",2)); //4
		System.out.println(characterReplacement("AAAAAB",1)); //6
		System.out.println(characterReplacement("ABAB",0)); //1
		System.out.println(characterReplacement("BAAA",0)); //3
		
	}
	
	//general formula - calculate window length
	//calculate highest frequency in window
	//subtrack window length - highest freq
	//if this value <=k, VALID.
	//ELSE INVALID
	
    public static int characterReplacement(String s, int k) {
        int left=0;
        int[] frequency = new int[26];//uppercase letters only
        int maxLength=0;
        
        //add first element
        for(int right=0; right<s.length(); right++) {
        	int index = s.charAt(right)-'A'; //gets index of first char
        	frequency[index]++; //increase frequency
        	
        	int maxFreq = 0;
        	//get highest frequency
        	for(int i=0; i<frequency.length; i++) {
        		maxFreq = Math.max(maxFreq, frequency[i]);
        		//we don't need to know which letter is the actual max frequency. Just what that number is
        	}
        	
        	while((right-left+1)-maxFreq>k) {
        		//while current window length - max freq > k -- means invalid
        		//remove left element
        		frequency[s.charAt(left) - 'A']--;
        		left++;
        		maxFreq = 0; //need to reset before we recalculate max freq otherwise it holds previous max freq and what if it's smaller this time?
        		//we recalculate freq after adding/removing anything from the window to make sure we are accurate every time we iterate through the 
        		//while loop. MEANING we have updated our frequencies after we remove the leftmost letter
            	for(int i=0; i<frequency.length; i++) {
            		maxFreq = Math.max(maxFreq, frequency[i]);
            	}
        	}
        	//else if valid, means calculate the longest substring
        	int windowLength = (right-left+1);
        	maxLength=Math.max(maxLength, windowLength);

        }
        return maxLength;
    }
    
//    we know this is sliding window because it talks about length of longest substring so we aren't given a specific length of the window, but we know it's 
//
//    we want to keep track of which characters appear the most, because this is the letter we want to switch others to. To maximize the length of the substring
//    - valid: replacements needed = window length - highest frequency
//
//    For "AAABB":
//    - Window length = 5
//    - Highest frequency = 3 (A)
//    - Replacements needed = 5 − 3 = 2
//    If k = 2, this window is valid
//    Window is INVALID when we need more than k replacements
//
//    AABC --> length = 4, highest frequency A - 2, Replacements needed 2, valid
//    AAABBC --> length = 6, highest freq - A - 3, Replacements needed 3. Invalid
//    BBBAC --> length = 5, highest freq - B - 3, replacements needed 2, valid
//    ABCDE --> length = 5, highest freq - all - 1, replacements needed 4, invalid
//
//    E: we could use an array for frequency mapping if it's only uppercase letters
//    F: we should shrink our window when invalid and grow it while it's valid
//
//    I guess I'm concerned that this didn't come to me at all. Like I would not have come up with the frequency stuff
//
//    In my mind, the algorithm is:
//    AABBA, k=1
//    start with left and right = 0
//    keep track of max substring length
//    - add first letter -- A
//    	window length = 1
//    	freq = 1
//    	replacements needed: window length - freq: 1-1: 0. 
//    replacements needed: 0. So this is valid. Max substring = 1 
//    - add second letter -- A so window is [A A]
//    	window length = 2
//    	freq = 2
//    	2-2=0. Valid
//    	max substring = 2
//    - add third letter -- B so window is [A A B]
//    	window length = 3
//    	highest freq = 2
//    	3-2=1. Valid (<=k)
//    	max substring = 3
//    - add fourth letter -- B so window is [A A B B]
//    	window length = 4
//    	highest freq = 2
//    	4-2=2. 2 IS NOT <=k so invalid
//    	WHILE INVALID. Shrink the left window until valid (remove left element and increase left pointer)
//    - remove first A and check if valid
//    	[A B B]
//    	length 3, freq 2, 3-2 <= k? yes. valid
//    	max substring = 3
//    - Add final A to window
//    	[A B B A]
//    	length = 4, freq = 2, 4-2<=k? NO. INVALID
//    - Remove first a from winow
//    	[B B A]
//    	length = 3, freq = 2, 3-2 <=k? yes. VALID
//    	max substring 3
//    CANNOT ADD ANYTHING ELSE FROM STRING S (right < s.length)
//    return max susbtring
    
    /*
     * Notes. In this case, adding the letter right away to the window is easier so we don't have to calculate length for a zero element window
     * we can have duplicates so do not use a set
     */
    
    
	
}
