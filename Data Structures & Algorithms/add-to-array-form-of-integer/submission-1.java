class Solution {
    public int[] addToArrayForm(int[] num, int k) {
        long NUM = 0;
        for (int n : num) {
            NUM = (NUM * 10) + n;
        }
        long RES = NUM + k;
        if (RES == 0) return new int[]{0};
        List<Integer> res = new ArrayList<>();
        while (RES > 0) {
            int digit = (int) (RES % 10);
            res.add(digit);
            RES /= 10;
        }
        Collections.reverse(res);
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
