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
    public int goodNodes(TreeNode root) {
        int maxSoFar = Integer.MIN_VALUE;



        return countGoodNodes(root,root.val);
        
    }

    public int countGoodNodes(TreeNode node, int maxSoFar)
    {
        if(node == null)
        {
            return 0;
        }
        int count =0;

        if(node.val >= maxSoFar)
        {
            count = 1;
        }

        maxSoFar = Math.max(maxSoFar,node.val);

        int left = countGoodNodes(node.left,maxSoFar);
        int right = countGoodNodes(node.right,maxSoFar);

        return count + left + right;

    }
}