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
        int[] diameter = {0};
        tree(root, diameter);
        return diameter[0];
    }
    private int tree(TreeNode root, int[] diameter){
        if(root==null){
            return 0;
        }
        int lh = tree(root.left, diameter);
        int rh = tree(root.right, diameter);
        diameter[0] = Math.max(diameter[0], lh+rh);
        return 1+Math.max(lh,rh);
    }
}