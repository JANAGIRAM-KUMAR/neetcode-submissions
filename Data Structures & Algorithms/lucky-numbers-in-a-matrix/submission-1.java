class Solution {
    public int[] luckyNumbers(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] rowMin = new int[rows];
        int[] colMax = new int[cols];
        
        for(int i = 0; i < rows; i++){
            int minVal = Integer.MAX_VALUE;
            for(int j = 0; j < cols; j++){
                minVal = Math.min(minVal, matrix[i][j]);
            }
            rowMin[i] = minVal;
        }

        
        for(int j = 0; j < cols; j++){
            int maxVal = Integer.MIN_VALUE;
            for(int i = 0; i < rows; i++){
                maxVal = Math.max(maxVal, matrix[i][j]);
            }
            colMax[j] = maxVal;
        }
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(rowMin[i] == colMax[j]){
                    res.add(rowMin[i]);
                }
            }
        }

        int n = res.size();
        if(n == 0) return new int[0];
        int[] ans = new int[n];
        int idx = 0;
        for(int r : res) ans[idx++] = r;

        //return ans;

        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}

// ROW MIN: 4 7
// COL MAX: 7 12

