class Solution {
    public long countPairs(int[] nums, int d) {
        // digitSum, [indexes]
        Map<Integer, List<Integer>> map = new HashMap<>();

        long ans = 0;
        for(int j = 0; j < nums.length; j++){
            int sum = digitSum(nums[j]);
            map.putIfAbsent(sum, new ArrayList<>());

            // j - i >= d 
            // j - d >= i
            List<Integer> validIdxs = map.get(sum);
            ans += upperBound(j - d, validIdxs);
            // for(int i: map.get(sum)) if(j - d >= i) ans++;

            map.get(sum).add(j);
        }
        return ans;
    }

    private int upperBound(int min, List<Integer> nums){
        int l = 0;
        int r = nums.size();
        while(l < r){
            int mid = l + (r-l)/2;
            if(nums.get(mid) <= min){
                l = mid + 1;
            }else{
                r = mid;
            }
        }
        return l;
    }

    public int digitSum(int num){
        int sum = 0;
        while(num > 0){
            sum += (num % 10);
            num /= 10;
        }
        return sum;
    }
}