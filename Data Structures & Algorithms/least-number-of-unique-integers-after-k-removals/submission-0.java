class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        Map<Integer, Integer> hm = new HashMap<>();
        for(int a : arr) hm.put(a, hm.getOrDefault(a,0)+1);
        if(k == 0) return hm.size();

        List<Integer> ls = new ArrayList<>();
        for(Map.Entry<Integer, Integer> e : hm.entrySet()){
            int val = e.getValue();
            ls.add(val);
        }

        Collections.sort(ls);
        int size = hm.size();
        for(int n : ls){
            if(k >= n){
                k-=n;
                size--;
            } else {
                break;
            }
        }
        return size;
    }


}

//1 1 2

