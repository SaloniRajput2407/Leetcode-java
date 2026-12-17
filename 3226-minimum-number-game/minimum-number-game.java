class Solution {
    public int[] numberGame(int[] nums) {
        int n = nums.length;
        //int[] ans = new int[n];
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele:nums) pq.add(ele);
        int i=0;
        while(pq.size()>0){
            int alice = pq.remove();
            int bob = pq.remove();
            nums[i++] = bob;
            nums[i++] = alice;
        }
        return nums;
    }
}