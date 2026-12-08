class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n==1) return 0;
        long sum = 0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        long avg= 0;
        long num=0;
        int ans=0;
        long minAvg = Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            sum-=nums[i];
            num+=nums[i];
            if(sum==0){
                avg = num/(i+1);
            }
            else avg =Math.abs( (num/(i+1))-(sum/(n-1-i)));
            if(avg<minAvg){
                minAvg = avg;
                ans = i;
            }
        }
        return ans;
    }
}