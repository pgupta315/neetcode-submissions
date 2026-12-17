

class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0, maxFreq = 0, len = s.length(), result=0;
        Map<Character, Integer> charCount = new HashMap<>();
        for (int r = 0; r < len; r++) {
            char currChar = s.charAt(r);
            int currCharCount = charCount.merge(currChar, 1, Integer::sum);
            maxFreq = Math.max(maxFreq, currCharCount);

            while ((r-l-maxFreq)+1 > k) {
                charCount.computeIfPresent(s.charAt(l), (key, v) -> v-1);
                l++;
            }
            result = Math.max(result, r-l+1);
        }
        return result;
    }
}
