class Solution {
    public int lengthOfLongestSubstring(String s) {
          int[] lastSeen = new int[128]; // ASCII; use 256 or a HashMap for extended charsets
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // lastSeen stores index + 1, so 0 means "never seen"
            if (lastSeen[c] > left) {
                left = lastSeen[c];
            }
            lastSeen[c] = right + 1;
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
