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
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }
        return helper(root);
    }
    private int helper(TreeNode root){
        if(root==null) return 0;

        int lm = helper(root.left);
        int rm = helper(root.right);
        
        int lh = height(root.left);
        int rh = height(root.right);
        int diameter_curr = lh+rh;

        return Math.max(diameter_curr, Math.max(lm,rm));
    }
    private int height(TreeNode root){
        if(root==null) return 0;
        return Math.max(height(root.left), height(root.right))+1;
    }
}
