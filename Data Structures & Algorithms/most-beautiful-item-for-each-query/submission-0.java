class Solution {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int[] item : items){
            int price = item[0];
            int beauty = item[1];
            map.put(price, Math.max(beauty, map.getOrDefault(price,0)));
        }

        for(int q : queries) map.putIfAbsent(q,0);

        List<Integer> arr = new ArrayList<>(map.keySet());
        Collections.sort(arr);

        int maxBeauty = 0;
        for(int a : arr){
            maxBeauty = Math.max(maxBeauty, map.get(a));
            map.put(a, maxBeauty);
        }

        int n = queries.length;
        int[] res = new int[n];
        for(int i = 0; i < n; i++){
            res[i] = map.getOrDefault(queries[i],0);
        }
        return res;
    }
}
