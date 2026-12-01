class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        int two = 0, three = 0, five = 0;
        for(int i = 1; i < n; i++){
            int a = dp[two] * 2;
            int b = dp[three] * 3;
            int c = dp[five] * 5;

            int ugly = Math.min(a, Math.min(b,c));
            dp[i] = ugly;
            if(ugly == a) two++;
            if(ugly == b) three++;
            if(ugly == c) five++;
        }
        return dp[n-1];
    }
}
