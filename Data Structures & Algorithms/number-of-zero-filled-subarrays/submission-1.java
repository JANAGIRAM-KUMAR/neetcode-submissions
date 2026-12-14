class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long res = 0;
        int cz = 0;
        for(int n : nums){
            if(n == 0){
                cz += 1;
                res += cz;
            } else {
                cz = 0;
            }
        }

        return res;
    }
}