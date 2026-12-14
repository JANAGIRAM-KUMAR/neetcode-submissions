class Solution {
    public String largestOddNumber(String nums) {
        int n = nums.length();
        int maxOdd = 0;
        int num = 0;
        for(int i = 0; i < n; i++){
            char c = nums.charAt(i);
            int digit = c - '0';
            if(digit % 2 == 1){
                num = (num * 10) + digit;
                maxOdd = Math.max(num, maxOdd);
            } else {
                num = 0;
            }
        }

        if(maxOdd == 0) return "";

        return String.valueOf(maxOdd);
    }
}
