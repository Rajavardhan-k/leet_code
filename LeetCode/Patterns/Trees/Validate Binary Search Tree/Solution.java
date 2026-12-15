class Solution {
    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<Integer> bl = new ArrayList<>();
        in(root, al, bl);
        Collections.sort(bl);
        HashSet<Integer> set = new HashSet<>(al);
        return al.equals(bl) && set.size() == al.size();
    }
    void in(TreeNode root, ArrayList<Integer> al, ArrayList<Integer> bl) {
        if (root == null) return;
        in(root.left, al, bl);
        al.add(root.val);
        bl.add(root.val);
        in(root.right, al, bl);
    }
}