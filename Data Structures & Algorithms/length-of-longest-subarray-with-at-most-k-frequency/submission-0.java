class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        int l = 0;
        int len = 0;
        for(int r = 0; r < n; r++){
            int curr = nums[r];
            map.put(curr,map.getOrDefault(curr,0)+1);
            while(map.get(curr) > k){
                int left = nums[l];
                map.put(left,map.get(left)-1);
                if(map.get(left) <= 0) map.remove(left);
                l++;
            }
            len = Math.max(len,r-l+1);
        }
        return len;
    }
}
