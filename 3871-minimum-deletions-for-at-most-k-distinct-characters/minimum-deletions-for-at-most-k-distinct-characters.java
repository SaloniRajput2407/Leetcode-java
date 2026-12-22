class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        int count=0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0) count++;
        }
        Arrays.sort(freq);
        int del = count-k;
        int ans = 0;
        for(int i=0;i<26;i++){
            if(del>0 && freq[i]!=0) {
                ans+=freq[i];
                del--;
                }
        }
        return ans;
    }
}