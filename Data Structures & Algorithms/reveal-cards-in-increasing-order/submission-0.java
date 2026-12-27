class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n = deck.length;
        Arrays.sort(deck);
        int[] res = new int[n];
        Deque<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < n; i++) q.offer(i);
        int idx = 0;
        while(!q.isEmpty()){
            int idx1 = 0;
            if(!q.isEmpty())  idx1 = q.poll();
            res[idx1] = deck[idx++];
            if(!q.isEmpty()) q.offer(q.poll());
        }

        return res;


    }
}

// 0 1 2 3 4 5 6 7 8 9
// 
