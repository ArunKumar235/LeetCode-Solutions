class Solution {
    public long countPairs(int[] nums, int d) {
        // 10^9 -> 9 * 9 (max digit sum)
        int[] freq = new int[82];

        long ans = 0;
        for(int j = 0; j < nums.length; j++){
            // j - i >= d
            // j - d >= i
            if(j - d >= 0){
                int eligibleDSum = digitSum(nums[j - d]);
                freq[eligibleDSum]++;
            }

            int dSum = digitSum(nums[j]);

            ans += freq[dSum];
        }
        return ans;
    }

    private int digitSum(int num){
        int sum = 0;
        while(num > 0){
            sum += (num % 10);
            num /= 10;
        }
        return sum;
    }
}