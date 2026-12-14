class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n = nums.length;
        int idx = 0;
        int[] res = new int[n-k+1];
        int l = 0;
        
        for(int r = 0; r < n; r++){
            if(r-l+1 == k){
                int max = nums[r];
                for(int i = l+1; i <= r; i++){
                    if(nums[i-1] + 1 != nums[i]){
                        max = -1; break;
                    } 
                }
                res[idx++] = max;
                l++;
            }
            
        }

        return res;
    }
}
