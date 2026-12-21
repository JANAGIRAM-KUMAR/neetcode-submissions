class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a,b) -> a[1]-b[1]);
        int n = pairs.length;
        int count = 0;
        int curr = pairs[0][1];
        for(int i = 1; i < n; i++){
            if(pairs[i][0] > curr){
                count++;
                curr = pairs[i][1];
            } 
        }
        return count+1;
    }
}
//[1,2] [4,5] [7,8] [0,10]