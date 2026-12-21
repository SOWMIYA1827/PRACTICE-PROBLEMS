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
    HashMap<Integer , Integer> map = new HashMap<>();
    int index = 0 ;

    public TreeNode construct(int[] preorder , int left , int right){
        if(left > right){
            return null ;
        }

        int element = preorder[index++];
        int mid = map.get(element);

        TreeNode root = new TreeNode(element);
        root.left = construct(preorder , left , mid-1);
        root.right = construct(preorder , mid+1 , right);

        return root ;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
          for(int i=0 ; i<inorder.length ; i++){
            map.put(inorder[i] , i);
          }   

          return construct(preorder , 0 , inorder.length - 1); 
    }
}