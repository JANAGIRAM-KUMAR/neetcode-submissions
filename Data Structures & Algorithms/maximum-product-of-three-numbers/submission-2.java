class Solution {
    public int maximumProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE, max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        for(int n : nums){
            int curr = n;
            if(curr >= max1){
                max3 = max2;
                max2 = max1;
                max1 = curr;
            } 
            else if(curr >= max2){
                max3 = max2;
                max2 = curr;
            } else if(curr > max3){
                max3 = curr;
            }

            if(curr <= min1){
                min2 = min1;
                min1 = curr;
            } else if(curr < min2){
                min2 = curr;
            }

        }

        return Math.max(min1*min2*max1, max1*max2*max3);
    }
}
