
class Solution {

    List<Integer> store;
    Map<TreeNode, TreeNode> parent;

    // Step 1: Store parent of every node
    public void dfs(TreeNode root, TreeNode prev) {
        if (root == null) {
            return;
        }

        parent.put(root, prev);

        dfs(root.left, root);
        dfs(root.right, root);
    }

    // Step 2: Find all nodes at distance k
    public void find(TreeNode root, TreeNode prev, int count, int k) {

        if (root == null) {
            return;
        }

        if (count == k) {
            store.add(root.val);
            return;
        }

        // Go left
        if (root.left != prev) {
            find(root.left, root, count + 1, k);
        }

        // Go right
        if (root.right != prev) {
            find(root.right, root, count + 1, k);
        }

        // Go to parent
        TreeNode p = parent.get(root);

        if (p != prev) {
            find(p, root, count + 1, k);
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        store = new ArrayList<>();
        parent = new HashMap<>();

        // Build parent references
        dfs(root, null);

        // Start searching from target
        find(target, null, 0, k);

        return store;
    }
}
