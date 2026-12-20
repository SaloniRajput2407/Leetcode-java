class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int x: stones) pq.add(x);
        while(pq.size()>1){
            int num1=pq.remove();
            int num2= pq.remove();
            if(num1==num2) continue;
            else pq.add(Math.abs(num1-num2));
        }
        if(pq.size()==0) return 0;
        return pq.remove();
    }
}