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
    void in(TreeNode root,List<Integer> al){
        if(root==null) return;
        in(root.left,al);
        al.add(root.val);
        in(root.right,al);
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        List<Integer> al=new ArrayList<>();
        in(root,al);
        int ans=0;
        for(int i=0;i<al.size();i++){
            if(al.get(i)>=low && al.get(i)<=high){
                ans=ans+al.get(i);
            }
        }
        return ans;
    }
}