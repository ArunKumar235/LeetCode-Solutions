class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;

        int l = matrix[0][0];
        int r = matrix[n-1][n-1];
        int ans = -1;

        while(l <= r){
            int mid = l + (r-l)/2;
            if(count(mid, matrix) >= k){
                ans = mid;
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }
        return ans;
    }

    // returns count of elements less than or equal to val
    private int count(int val, int[][] matrix){
        int r = 0;
        int c = matrix[0].length-1;

        int count = 0;
        while(r < matrix.length && c >= 0){
            if(matrix[r][c] <= val){
                r++;
                count += (c+1);
            }else{
                c--;
            }
        }
        return count;
    }
}