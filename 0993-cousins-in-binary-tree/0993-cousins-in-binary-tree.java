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
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root == null){
            return false ;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
          int size = q.size();
          boolean foundx = false ;
          boolean foundy = false ;

          for(int i=0 ; i<size ; i++){
             TreeNode current = q.poll();

             if(current.left != null && current.right != null){
              if(current.left.val == x && current.right.val == y || current.left.val == y && current.right.val == x ){
                return false ;
              }
             }

             if(current.val == x){
               foundx = true ;
             }
             if(current.val == y){
              foundy = true ;
             }

             if(current.left != null){
              q.offer(current.left);
             }

             if(current.right != null){
              q.offer(current.right);
             }
          }

          if(foundx && foundy){
            return true ;
          }

          if(foundx || foundy){
            return false ;
          }
        }
        return false ;
    }
}