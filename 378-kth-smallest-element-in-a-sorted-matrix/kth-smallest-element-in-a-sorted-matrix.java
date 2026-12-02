class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        // row, col, val
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        int n = matrix.length;
        for(int r = 0; r < Math.min(n, k); r++){
            minHeap.offer(new int[]{r, 0, matrix[r][0]});
        }

        for(int i = 0; i < k-1; i++){
            int[] ele = minHeap.poll();
            int r = ele[0];
            int c = ele[1];
            int v = ele[2];
            if(c+1 < n){
                minHeap.offer(new int[]{r, c+1, matrix[r][c+1]});
            }
        }
        return minHeap.poll()[2];
    }
}