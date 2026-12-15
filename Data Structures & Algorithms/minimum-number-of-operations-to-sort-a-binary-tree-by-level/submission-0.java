/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int minimumOperations(TreeNode root) {
        if(root == null) return 0;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int minOprs = 0;
        while(!q.isEmpty()){
            int size = q.size();
            int[] levelElements = new int[size];
            for(int i = 0; i < size; i++){
                TreeNode curr = q.poll();
                levelElements[i] = curr.val;

                if(curr.left != null) q.offer(curr.left);
                if(curr.right != null) q.offer(curr.right);
            }
            minOprs += countSwaps(levelElements);
        }

        return minOprs;

    }

    public int countSwaps(int[] arr){
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for(int i = 0; i < n; i++){
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }
        Arrays.sort(pairs, (a,b) -> {
            if(a[0] != b[0]) return a[0]-b[0];
            return a[1]-b[1];
        });
        int swaps = 0;
        boolean[] visited = new boolean[n];
        for(int i = 0; i < n; i++){
            if(visited[i] || pairs[i][1] == i) continue;
            int cycle = 0;
            int j = i;
            while(!visited[j]){
                visited[j] = true;
                j = pairs[j][1];
                cycle++;
            }
            if(cycle > 1){
                swaps += (cycle-1);
            }
        }
        return swaps;
    }
}
