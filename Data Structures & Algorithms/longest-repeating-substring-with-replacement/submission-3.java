

class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0, maxFreqFoundSoFarInTheWindow = 0, len = s.length(), result=0;
        Map<Character, Integer> charCount = new HashMap<>();
        for (int r = 0; r < len; r++) {
            char currChar = s.charAt(r);
            int currCharCount = charCount.merge(currChar, 1, Integer::sum);
            maxFreqFoundSoFarInTheWindow = Math.max(maxFreqFoundSoFarInTheWindow, currCharCount);

            while ((r-l-maxFreqFoundSoFarInTheWindow)+1 > k) {
                charCount.computeIfPresent(s.charAt(l), (key, v) -> v-1);
                l++;
            }
            result = Math.max(result, r-l+1);
        }
        return result;
    }
}
