class Solution {
    int ans = 0;
    int count = 0;
    void inorder(TreeNode root) {
        if (root == null || count <= 0) return;
        inorder(root.left);
        count--;
        if (count == 0) {
            ans = root.val;
            return;
        }
        inorder(root.right);
    }
    public int kthSmallest(TreeNode root, int k) {
        count=k;
        inorder(root);
        return ans;
    }
}