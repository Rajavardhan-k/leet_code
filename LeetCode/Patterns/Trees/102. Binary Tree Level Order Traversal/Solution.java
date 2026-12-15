class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) return levels;
        Queue<TreeNode> q = new LinkedList<>(List.of(root));
        while (!q.isEmpty()) {
            List<Integer> row = new ArrayList<>();
            for (int i = q.size(); i > 0; i--) {
                TreeNode cur = q.poll();
                row.add(cur.val);
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            levels.add(row);
        }
        return levels;
    }
}
