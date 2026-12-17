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
    public int maxLevelSum(TreeNode root) {
          
       if(root == null) return 0 ;

      long maxsum = Long.MIN_VALUE ;
      int level = 0 ;
      int finallevel = 0 ;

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

        if(sum > maxsum){
          maxsum = sum;
          finallevel = level;
        }
        level++;
       }
       
       return finallevel+1 ;
    }
}