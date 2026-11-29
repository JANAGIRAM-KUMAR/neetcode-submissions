class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        if(n == k) return 0;
        int l = 0;
        int maxSum = 0;
        int sum = 0;
        for(int r = 0; r < n; r++){
            sum += nums[r];
            if(r-l+1 == k){
                maxSum = Math.max(maxSum, sum);
                sum -= nums[l];
                l++;
            }
        }
        return maxSum;
    }
}
