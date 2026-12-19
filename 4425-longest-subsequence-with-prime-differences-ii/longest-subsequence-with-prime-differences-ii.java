class Solution {
    int[] spf;
    public int longestGoodSubsequence(int[] nums) {
        int max = 0;
        for(int num: nums) max = Math.max(num, max);
        
        buildSPF(max);

        int[] lgs = new int[nums.length];
        Arrays.fill(lgs, 1);

        int ans = 1;

        for(int i = 0; i < nums.length; i++){
            for(int j = i+1; j < nums.length; j++){
                int diff = Math.abs(nums[j] - nums[i]);
                
                if(isPrime(diff)){
                    lgs[j] = Math.max(lgs[j], lgs[i]+1);
                    ans = Math.max(ans, lgs[j]);
                }
            }
        }
        return ans;
    }

    public boolean isPrime(int num){
        if(num < 2) return false;
        return spf[num] == num;
    }

    public void buildSPF(int max){
        spf = new int[max+1];
        
        for(int i = 0; i <= max; i++) spf[i] = i;

        for(int i = 2; i*i <= max; i++){
            if(spf[i] == i){
                for(int j = i * i; j <= max; j += i){
                    if(spf[j] == j){
                        spf[j] = i;
                    }       
                }
            }
        }
    }
}