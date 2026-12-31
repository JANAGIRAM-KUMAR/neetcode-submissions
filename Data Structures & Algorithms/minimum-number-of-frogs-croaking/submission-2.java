class Solution {
    public int minNumberOfFrogs(String croak) {
        int c = 0, r = 0, o = 0, a = 0;
        int active = 0;
        int max = 0;
        for(char ch : croak.toCharArray()){
            if(ch == 'c'){
                c += 1;
                active += 1;
                max = Math.max(max,active);
            } else if(ch == 'r' && c > 0){
                c -= 1;
                r += 1;
            } else if(ch == 'o' && r > 0){
                r -= 1;
                o += 1;
            } else if(ch == 'a' && o > 0){
                o -= 1;
                a += 1;
            } else if(ch == 'k' && a > 0){
                a -= 1;
                active -= 1;
            } else {
                return -1;
            }
        }

        return active == 0 ? max : -1;
    }
}