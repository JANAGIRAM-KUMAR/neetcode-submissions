class Solution {
    public int minimumLength(String s) {
        if(s.length() == 1) return 1;
        int n = s.length();
        int l = 0, r = n-1;
        while(l < r){
            if(s.charAt(l) == s.charAt(r)){
                l++; r--;
            } else {
                break;
            }
        }
        return r-l+1;
    }
}
