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
    private int ans =Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root){
        if(root==null) return 0;
        int left=Math.max(0,maxDownPath(root.left));
        int right=Math.max(0,maxDownPath(root.right));
        ans = Math.max(ans, root.val + left + right);
        maxPathSum(root.left);
        maxPathSum(root.right);
        return ans;
    }
    private int maxDownPath(TreeNode node){
        if(node==null) return 0;
        int left_=Math.max(0,maxDownPath(node.left));
        int right_=Math.max(0,maxDownPath(node.right));
        return node.val + Math.max(left_, right_);
    }
}