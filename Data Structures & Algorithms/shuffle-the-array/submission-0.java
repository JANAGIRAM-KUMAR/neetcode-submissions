class Solution {
    public int[] shuffle(int[] nums, int n) {
        if(nums.length <= 2) return nums;
        int[] res = new int[n*2];
        int l = 0, r = n;
        int idx = 0;
        while(r < n*2){
            res[idx++] = nums[l];
            res[idx++] = nums[r];
            l++;
            r++;
        }

        return res;
        

    }  
}


// [1,2,3,4,1,2,3,4]
// n = 4