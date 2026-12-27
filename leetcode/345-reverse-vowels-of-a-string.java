/*
 * Reverse Vowels of a String
 * Difficulty: Easy
 *
 * Given a string s, reverse only all the vowels in the string and return it.

The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.

 
Example 1:


Input: s = "IceCreAm"

Output: "AceCreIm"

Explanation:

The vowels in s are ['I', 'e', 'e', 'A']. On reversing the vowels, s becomes "AceCreIm".


Example 2:


Input: s = "leetcode"

Output: "leotcede"


 
Constraints:


	1 <= s.length <= 3 * 105
	s consist of printable ASCII characters.


 */


class Solution {
    public String reverseVowels(String s) {
        char[] array = s.toCharArray();

        int left = 0;
        int right = array.length - 1;

        while (left < right) {

            while (left < right && !isVowel(array[left])) {
                left++;
            }

            while (left < right && !isVowel(array[right])) {
                right--;
            }

            if (left < right) {
                char temp = array[left];
                array[left] = array[right];
                array[right] = temp;

                left++;
                right--;
            }
        }

        return new String(array);
    }

    boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i'
            || ch == 'o' || ch == 'u'
            || ch == 'A' || ch == 'E' || ch == 'I'
            || ch == 'O' || ch == 'U';
    }
}