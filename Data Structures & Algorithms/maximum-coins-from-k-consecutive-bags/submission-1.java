class Solution {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a,b) -> a[1]-b[1]);
        int n = coins.length;
        int l = 0;
        long maxCoins = 0;
        long sum = 0;
        for(int r = 0; r < n; r++){
            sum += (long) (coins[r][1] - coins[r][0] + 1) * coins[r][2];
            while(coins[r][1]-coins[l][1]+1 > k){
                sum -= (long) (coins[l][1] - coins[l][0] + 1) * coins[l][2];
                l++;
            }
            long extra = (long) Math.max(0, coins[r][1] - coins[l][0]+1-k) * coins[l][2];
            maxCoins = Math.max(maxCoins,sum-extra);
        }
        sum = 0;
        int r = n-1;
        for(l = n-1; l >= 0; l--){
            sum += (long) (coins[l][1] - coins[l][0] + 1) * coins[l][2];
            while(coins[r][0] - coins[l][0]+1 > k){
                sum -= (long) (coins[r][1] - coins[r][0] + 1) * coins[r][2];
                r--;
            }
            long extra = (long) Math.max(0, coins[r][1] - coins[l][0]+1-k) * coins[r][2];
            maxCoins = Math.max(maxCoins,sum-extra);
        }
        return maxCoins;
    }
}

// 1 2 3 4 5 6 7 8 9 10
// 2 2 2 0 4 4 0 1 1 1 

