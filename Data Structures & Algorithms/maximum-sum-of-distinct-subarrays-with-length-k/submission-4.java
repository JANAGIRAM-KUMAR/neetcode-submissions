class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        if(n < k) return 0;
        Set<Integer> set = new HashSet<>();
        int l = 0;
        long maxSum = 0;
        long sum = 0;
        for(int r = 0; r < n; r++){
            while(set.contains(nums[r])){
                sum -= nums[l];
                set.remove(nums[l]);
                l++;
            }

            sum += nums[r];
            set.add(nums[r]);

            if(set.size() == k){
                maxSum = Math.max(maxSum, sum);
                sum -= nums[l];
                set.remove(nums[l]);
                l++;
            }
        }
        return maxSum;
    }
}
