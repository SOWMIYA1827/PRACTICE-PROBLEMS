
class Solution {

    Set<Integer> set = new HashSet<>();
    List<TreeNode> result = new ArrayList<>();

    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {

        // Step 1: Store target values
        for (int val : to_delete) {
            set.add(val);
        }

        // Step 2: Traverse the tree
        dfs(root, true);

        return result;
    }

    public TreeNode dfs(TreeNode root, boolean isRoot) {

        if (root == null) {
            return null;
        }

        // Step 3: Check target
        boolean target = set.contains(root.val);

        // Step 4: If not target and new root
        if (!target && isRoot) {
            result.add(root);
        }

        // Step 5: If target, children become new roots
        root.left = dfs(root.left, target);
        root.right = dfs(root.right, target);

        // Step 6: Remove target node
        if (target) {
            return null;
        }

        return root;
    }
}
