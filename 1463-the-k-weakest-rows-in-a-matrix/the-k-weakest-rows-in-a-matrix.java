class Solution {
    public class pair implements Comparable<pair>{
    int s;
    int idx;
    pair(int s,int idx){
        this.s = s;
        this.idx = idx;
    }
    public int compareTo(pair p){
        if(this.s==p.s) return this.idx-p.idx;
        return this.s-p.s;
    }
}
    public int[] kWeakestRows(int[][] mat, int k) {
        int n = mat.length;
        int m = mat[0].length;
        PriorityQueue<pair> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<n;i++){
            int sum =0;
            for(int j=0;j<m;j++){
                sum+=mat[i][j];
            }
            maxHeap.add(new pair(sum,i));
            if(maxHeap.size()>k) maxHeap.remove();
        }
        int ans[] = new int[k];
        k--;
        while(maxHeap.size()>0){
            pair top = maxHeap.remove();
            ans[k--] =top.idx;
        }
        return ans;
    }
}