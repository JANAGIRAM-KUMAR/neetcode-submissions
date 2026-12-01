class Solution {
    public int minOperations(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int count = 0;
        for(int i = 0; i < n-1; i++){
            if(arr[i] == arr[i+1]){
                if(arr[i+1] == '1') arr[i+1] = '0';
                else arr[i+1] = '1';
                count++;
            }
        }
        return count;
    }
}

// 1111