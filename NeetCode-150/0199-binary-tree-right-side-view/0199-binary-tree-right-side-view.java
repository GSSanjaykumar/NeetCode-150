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
    public List<Integer> rightSideView(TreeNode root) {
        
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> queue = new  ArrayDeque<>();

        if(root == null)
        {
            return result;
        }

        queue.offerLast(root);

        while(!queue.isEmpty())
        {
            int size = queue.size();

            for(int i=0;i<size;i++)
            {
                TreeNode x = queue.pollFirst();

                if(i == size-1)
                {
                    result.add(x.val);
                }

                if(x.left != null)
                {
                    queue.offerLast(x.left);
                }

                if(x.right != null)
                {
                    queue.offerLast(x.right);
                }
            }

            

        }
        return result;
        
    }
}