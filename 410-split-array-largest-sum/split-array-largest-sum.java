class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0;
        int r = 0;
        for(int num: nums){ 
            l = Math.max(l, num);
            r += num;
        }

        int ans = -1;
        while(l <= r){
            int mid = l + (r-l)/2;
            if(check(mid, nums, k)){
                ans = mid;
                r = mid - 1; 
            }else{
                l = mid + 1;
            }
        }
        return ans;
    }

    // check if array could be split into k subarrays, with maxSum as maximum subarray sum
    private boolean check(int maxSum, int[] nums, int k){
        int subSum = 0;
        int count = 1;
        for(int num: nums){
            if(subSum + num > maxSum){
                count++;
                subSum = num;
            }else{
                subSum += num;
            }

            if(count > k) return false;
        }
        return true;
    }
}