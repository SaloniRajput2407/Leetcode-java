class Solution {
    public int lengthOfLongestSubstring(String s) {
        // int[] lastSeen = new int[128];
        // for (int i = 0; i < 128; i++)  lastSeen[i] = -1;
        // int left = 0;
        // int maxLength = 0;
        // for (int right = 0; right < s.length(); right++) {
        //     char ch = s.charAt(right);
        //     if (lastSeen[ch] >= left) left = lastSeen[ch] + 1;
        //     lastSeen[ch] = right;
        //     maxLength = Math.max(maxLength, right - left + 1);
        // }
        // return maxLength;
        HashSet<Character> set = new HashSet<>();
        int i=0,j=0;
        int maxlen = 0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else{
                int len = j-i;
                maxlen = Math.max(len,maxlen);
                while(s.charAt(i)!= s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;
            }
        }
        int len = j-i;
        maxlen = Math.max(maxlen,len);
        return maxlen;
    }
}