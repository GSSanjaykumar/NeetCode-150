

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();
        boolean leftToRight = true;

        if (root == null) {
            return result;
        }

        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offerLast(root);

        while (!queue.isEmpty()) {

            List<Integer> level = new ArrayList<>();
            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode x = queue.pollFirst();

                level.add(x.val);

                if (x.left != null) {
                    queue.offerLast(x.left);
                }

                if (x.right != null) {
                    queue.offerLast(x.right);
                }
            }

            if (!leftToRight) {
                Collections.reverse(level);
            }

            result.add(level);

            leftToRight = !leftToRight;
        }

        return result;
    }
}
