class Solution {
    public int nthUglyNumber(int n) {
        int u = 1;
        int count = 0;
        while(count != n){
            if(isUgly(u)){
                count++;
                if(count == n) return u;
            }
            u++;
        }
        return u;
    }

    public boolean isUgly(int n){
        if(n == 1) return true;
        while(n % 2 == 0) n/=2;
        while(n % 3 == 0) n/=3;
        while(n % 5 == 0) n/=5;
        return n == 1;
    }
}
