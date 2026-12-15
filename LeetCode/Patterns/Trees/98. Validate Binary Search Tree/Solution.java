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
    public boolean isValidBST(TreeNode root) {
        if(root==null) return true;
        ArrayList<Integer> al=new ArrayList<>();
        ArrayList<Integer> bl=new ArrayList<>();
        in(root,al,bl);
        Collections.sort(bl);
        return al.equals(bl);
        
    }
    void in(TreeNode root,ArrayList<Integer> al,ArrayList<Integer>bl){
        if(root==null) return;
        in(root.left,al,bl);
        al.add(root.val);
        bl.add(root.val);
        in(root.right,al,bl);
    }
}