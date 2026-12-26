class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int[] freq = new int[100];
        for(int ele: bulbs){
            freq[ele-1]++;
        }
        for(int i=0;i<100;i++){
            if(freq[i]%2==1) ans.add(i+1);
        }
        return ans;
    }
}