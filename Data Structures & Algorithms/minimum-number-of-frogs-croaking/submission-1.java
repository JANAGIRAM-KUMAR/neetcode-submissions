class Solution {
    public int minNumberOfFrogs(String croak) {
        Map<Character,Integer> map = new HashMap<>();
        for(char c : croak.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        if(map.size() < 5) return -1;
        int min = Integer.MAX_VALUE;
        for(Map.Entry<Character,Integer> e : map.entrySet()){
            int val = e.getValue();
            if(val < min) min = val;
        }
        int count = 0;
        for(Map.Entry<Character,Integer> e : map.entrySet()){
            int val = e.getValue();
            if(val == min){
                count++;
                continue;
            } 
            else return -1;
        }

        return min;
    }
}
