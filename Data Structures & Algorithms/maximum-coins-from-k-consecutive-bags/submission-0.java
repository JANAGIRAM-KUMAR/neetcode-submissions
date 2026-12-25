class Solution {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a,b) -> a[1]-b[1]);
        Map<Integer, Integer> map = new HashMap<>();
        for(int[] c : coins){
            int s = c[0];
            int e = c[1];
            int cost = c[2];
            for(int i = s; i <= e; i++){
                map.put(i,cost);
            }
        }
        int n = coins.length;
        int st = coins[0][0];
        int end = coins[n-1][1];
        int l = st;
        int maxCoins = 0;
        int sum = 0;
        for(int r = st; r <= end; r++){
            if(map.containsKey(r)) sum += map.get(r);
            if(r-l+1 == k){
                int left = 0;
                if(map.containsKey(l)) left = map.get(l);
                maxCoins = Math.max(maxCoins,sum);
                sum -= left;
                l++;
            }
        }
        return maxCoins;
    }
}

// 1 2 3 4 5 6 7 8 9 10
// 2 2 2 0 4 4 0 1 1 1 

