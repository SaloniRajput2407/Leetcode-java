class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int ans = 0;
        for(int num:map.keySet()){
            if(map.get(num)%k==0) ans+=(num*map.get(num)); 
        }
        return ans;
    }
}