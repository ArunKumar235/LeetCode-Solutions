class Solution {
    public int findKthNumber(int m, int n, int k) {
        int l = 1;
        int r = m * n;

        int ans = 1;
        while(l <= r){
            int mid = l + (r-l)/2;
            if(count(mid, m, n) >= k){ // we use >= for ans, since we used count of <= val
                ans = mid;
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }
        return ans;
    }

    // count of elements <= val, in table
    private int count(int val, int m, int n){
        int r = 1;
        int c = n;

        int count = 0;
        while(r <= m && c >= 1){
            if(r * c <= val){
                r++;
                count += c;
            }else{
                c--;
            }
        }
        return count;
    }
}