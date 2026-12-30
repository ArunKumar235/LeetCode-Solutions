class Solution {
    public int minimumTime(String s) {
        int n = s.length();

        int left = 0;
        int cost = n;

        for(int i = 0; i < n; i++){
            int mid = (s.charAt(i)-'0') * 2;
            
            left = Math.min(left + mid,  i+1);

            int right = n-i-1;

            cost = Math.min(cost, left + right);
        }
        return cost;
    }
}