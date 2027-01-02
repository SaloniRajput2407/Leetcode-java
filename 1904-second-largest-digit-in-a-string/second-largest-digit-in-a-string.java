class Solution {
    public int secondHighest(String s) {
       PriorityQueue<Integer> pq = new PriorityQueue<>();
       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(Character.isDigit(ch)){
            int num = ch-'0';
            if(!pq.contains(num)) pq.add(num);
        }
        if(pq.size()>2) pq.remove();
       } 
       if(pq.size()==2) return pq.peek();
       return -1;
    }
}