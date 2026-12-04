class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {
        Set<Integer> children = new HashSet<>();
        Map<Integer, TreeNode> map = new HashMap<>();
        for(int[] description : descriptions){
            TreeNode parent = null;
            TreeNode child = null;
            if(map.containsKey(description[0])) parent = map.get(description[0]);
            else{
                parent = new TreeNode(description[0]);
                map.put(description[0],parent);
            }
            if(map.containsKey(description[1])) child = map.get(description[1]);
            else{
                child = new TreeNode(description[1]);
                map.put(description[1],child);
            } 
            if(description[2] == 1){
                parent.left = child;
            } else {
                parent.right = child;
            }
            children.add(description[1]);
        }

        TreeNode root = null;
        for(int[] d : descriptions){
            if(children.contains(d[0])) continue;
            else root = map.get(d[0]);
        }

        return root;
    }
}
