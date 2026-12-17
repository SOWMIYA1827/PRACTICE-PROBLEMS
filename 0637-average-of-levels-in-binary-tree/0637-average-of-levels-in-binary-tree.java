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
    public List<Double> averageOfLevels(TreeNode root) {
       List<Double> store = new LinkedList<>();

      if(root == null) return store ;

       Queue<TreeNode> q = new LinkedList<>();
       q.offer(root);

       while(!q.isEmpty()){
        int size = q.size();
        long sum = 0 ;

        for(int i=0 ; i<size ; i++){
           TreeNode current = q.poll();

          if(current.left != null){
            q.offer(current.left);
          }

          if(current.right != null){
            q.offer(current.right);
          }

          sum += current.val ;
        }

        double num = (double)sum/size ;
        store.add(num);
       }
       return store ;
    }
}