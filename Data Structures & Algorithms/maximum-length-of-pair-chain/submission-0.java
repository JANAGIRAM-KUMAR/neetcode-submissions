class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a,b) -> a[1]-b[1]);
        int n = pairs.length;
        int count = 0;
        for(int i = 0; i < n-1; i++){
            int curr = pairs[i][1];
            int next = pairs[i+1][0];
            if(curr < next) count++;
        }
        return count+1;
    }
}
//[1,2] [4,5] [7,8] [0,10]