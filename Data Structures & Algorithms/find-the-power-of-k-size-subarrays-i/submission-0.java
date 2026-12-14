class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n = nums.length;
        int idx = 0;
        int[] res = new int[n-k+1];
        int l = 0;
        for(int r = 0; r < n; r++){

            if(r-l+1 == k){
                if(nums[r] == nums[l] + k - 1){
                    res[idx++] = nums[r];
                } else {
                    res[idx++] = -1;
                }
                l++;
            }
            
        }

        return res;
    }
}
