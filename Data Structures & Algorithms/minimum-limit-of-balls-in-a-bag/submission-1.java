class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        List<Integer> list = new ArrayList<>();
        for(int n : nums) list.add(n);
        while(maxOperations > 0){
            int n = list.size();
            int curr = findMax(list);
            int split1 = (int) Math.ceil((double)curr/2);
            int split2 = curr - split1;
            list.remove(Integer.valueOf(curr));
            list.add(split1);
            list.add(split2);
            maxOperations--;
        }

        return findMax(list);

    }

    public int findMax(List<Integer> list){
        int n = list.size();
        int max = 0;
        for(int i = 0; i < n; i++){
            max = Math.max(max, list.get(i));
        }
        return max;
    }
}


