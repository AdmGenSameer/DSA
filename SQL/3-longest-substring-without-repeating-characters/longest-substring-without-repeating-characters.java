class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int len = 0;
        int maxLen = 0;
        Map <Character , Integer> ndp = new HashMap<>();
        char [] m = s.toCharArray();
        for(int right = 0; right<m.length; right++){
            ndp.put(m[right],ndp.getOrDefault(m[right],0)+1);

            while (ndp.get(m[right]) > 1) {
        ndp.put(m[left], ndp.get(m[left]) - 1);
        left++;
    }
            len = right - left +1;
            maxLen = Math.max(maxLen,len);
        }
        return maxLen;
    }
}