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
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        
        checkHeight(root);
        return diameter;
        
    }

    public int checkHeight(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }

        int left = checkHeight(root.left);
        int right = checkHeight(root.right);

        diameter = Math.max(diameter,left+right);

        return 1 + Math.max(left,right);

    }
}