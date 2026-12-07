
import java.util.*;

class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {

        List<List<Integer>> result = new LinkedList<>();

        // If the tree is empty, return an empty list
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

            int size = queue.size();

            List<Integer> level = new ArrayList<>();

            // Process all nodes at the current level
            for (int i = 0; i < size; i++) {

                TreeNode current = queue.poll();

                level.add(current.val);

                // Add left child to the queue
                if (current.left != null) {
                    queue.offer(current.left);
                }

                // Add right child to the queue
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }

            // Insert the current level at the beginning
            result.add(0, level);
        }

        return result;
    }
}
