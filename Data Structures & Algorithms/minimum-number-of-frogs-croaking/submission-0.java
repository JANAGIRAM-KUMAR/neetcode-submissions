class Solution {
    public int minNumberOfFrogs(String croak) {
        int[] count = new int[26];
        for(char c : croak.toCharArray()){
            count[c-'a']++;
        }

        int min = count[0];
        for(int i = 1; i < 26; i++){
            if(count[i] == 0) continue;
            else if(count[i] == min) continue;
            else return -1;
        }

        return min;
    }
}
