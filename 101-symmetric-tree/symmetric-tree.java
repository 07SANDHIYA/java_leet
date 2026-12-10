class Solution {
    public boolean isSymmetric(TreeNode root) {
        return isMirror(root.left, root.right);
    }

    public boolean isMirror(TreeNode p, TreeNode q) {

        // Both nodes are null
        if (p == null && q == null) {
            return true;
        }

        // Only one node is null
        if (p == null || q == null) {
            return false;
        }

        // Check values and mirror positions
        return (p.val == q.val) &&
               isMirror(p.left, q.right) &&
               isMirror(p.right, q.left);
    }
}