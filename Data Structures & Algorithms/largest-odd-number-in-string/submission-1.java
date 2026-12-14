class Solution {
    public String largestOddNumber(String nums) {
        int n = nums.length();
        for(int i = n-1; i >= 0; i--){
            char c = nums.charAt(i);
            int digit = c - '0';
            if(digit % 2 == 0){
                continue;
            } else {
                return nums.substring(0,i+1);
            }
        }
        return "";
    }
}
