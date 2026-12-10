class Solution {
    public int minimumLength(String s) {
        if(s.length() == 1) return 1;
        int n = s.length();
        int l = 0, r = n-1;
        while(l <= r){
            if(s.charAt(l) == s.charAt(r)){
                while(l <= r && s.charAt(l) == s.charAt(r)){
                    l++; 
                }
                if(l > 0){
                    while(l <= r && s.charAt(l-1) == s.charAt(r)){
                        r--;
                    }
                }
            } else {
                break;
            }
        }
        return r-l+1;
    }
}
