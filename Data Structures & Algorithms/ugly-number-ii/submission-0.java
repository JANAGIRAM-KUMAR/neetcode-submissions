class Solution {
    public int nthUglyNumber(int n) {
        int u = 0;
        int count = 0;
        while(count != n){
            if(isUgly(u)){
                count++;
            }
            u++;
        }
        return u-1;
    }

    public boolean isUgly(int n){
        if(n==0) return false;
        if(n == 1) return true;
        while(n % 2 == 0) n/=2;
        while(n % 3 == 0) n/=3;
        while(n % 5 == 0) n/=5;
        return n == 1;
    }
}
