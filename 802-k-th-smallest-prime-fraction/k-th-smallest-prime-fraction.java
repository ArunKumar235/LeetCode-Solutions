class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        double left = 0.0, right = 1.0;

        while(left < right){
            double mid = left + (right - left)/2.0;
            // total number of valid fractions in the array <= mid
            int count = 0;
            double p = 0.0, q = 1.0;
            int i = 0, j = 1;

            while(i < n && j < n){
                if(1.0*arr[i] / arr[j] <= mid){
                    count += (n - j);
                    if(p / q < 1.0*arr[i] / arr[j]){
                        p = arr[i];
                        q = arr[j];
                    }
                    i++;
                }else{
                    j++;
                }
            }

            if(count == k){
                return new int[]{(int)p, (int)q};
            }else if(count < k){
                left = mid;
            }else{
                right = mid;
            }
        }
        return new int[]{};
    }
}