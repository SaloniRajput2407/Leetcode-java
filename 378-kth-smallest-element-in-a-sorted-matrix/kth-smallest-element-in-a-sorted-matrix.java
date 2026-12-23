class Solution {
    public int kthSmallest(int[][] matrix, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int n = matrix.length;

        // Add all elements into the min heap
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                pq.add(matrix[i][j]);
            }
        }

        // Remove k-1 smallest elements
        for (int i = 1; i < k; i++) {
            pq.poll();
        }

        // kth smallest element
        return pq.poll();
    }
}