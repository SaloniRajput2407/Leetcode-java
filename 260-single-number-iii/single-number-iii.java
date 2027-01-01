class Solution {
    public int[] singleNumber(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num:nums) {
            if(set.contains(num)) set.remove(num);
            else set.add(num);
        }
        int[] ans = new int[2];
        Iterator<Integer> it = set.iterator();

        ans[0] = it.next();
        ans[1] = it.next();

        return ans;
    }
}