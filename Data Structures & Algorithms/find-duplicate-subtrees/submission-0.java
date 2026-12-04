class Solution {
    Map<String, Integer> map = new HashMap<>();
    List<TreeNode> res = new ArrayList<>();
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        String r = serialize(root);
        return res;
    }

    public String serialize(TreeNode root){
        if(root == null) return "@";
        String left = serialize(root.left);
        String right = serialize(root.right);
        String curr = root.val+ "," + left+ "," + right;

        if(map.containsKey(curr)){
            if(map.get(curr) == 1) res.add(root);
        }
        map.put(curr, map.getOrDefault(curr,0)+1);
        return curr;
    }
}
