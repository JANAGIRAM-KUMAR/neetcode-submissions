class Solution {
    public String customSortString(String order, String s) {
        Map<Character, Integer> map = new HashMap<>();
        int idx = 0;
        for(char o : order.toCharArray()) map.put(o,idx++);
        List<int[]> ls = new ArrayList<>();
        for(char c : s.toCharArray()){
            ls.add(new int[]{(int) c-'a', map.getOrDefault(c,26)});
        }

        Collections.sort(ls, (a,b) -> a[1] - b[1]);
        StringBuilder sb = new StringBuilder();
        for(int[] n : ls){
            sb.append((char) (n[0]+'a'));
        }
        return sb.toString();
    }
}