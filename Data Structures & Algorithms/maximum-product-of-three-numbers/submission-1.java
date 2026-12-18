class Solution {
    public int maximumProduct(int[] nums) {
        int max1 = 0, max2 = 0, max3 = 0;
        int sign = 1;
        for(int n : nums){
            sign = n < 0 ? -1 : 1;
            int curr = Math.abs(n);
            if(curr > Math.abs(max1)){
                max3 = max2;
                max2 = max1;
                max1 = curr * sign;
            } 
            else if(curr > Math.abs(max2) && curr < Math.abs(max1)){
                max3 = max2;
                max2 = curr * sign;
            } else if(curr > Math.abs(max1) && curr < Math.abs(max2)){
                max3 = curr * sign;
            }
        }
        return max1 * max2 * max3;
    }
}
