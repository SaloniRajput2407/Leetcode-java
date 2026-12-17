import java.util.* ;
class Solution {
    public int maxProduct(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele: nums) pq.add(ele);
        return( pq.remove()-1)*(pq.remove()-1);
    }
}