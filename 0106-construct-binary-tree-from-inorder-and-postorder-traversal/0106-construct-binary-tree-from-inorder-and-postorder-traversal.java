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
    int index ;

    public TreeNode construct(int[] postorder , int left , int right ){
        if(left > right){
            return null ;
        }

        int element = postorder[index--];
        int mid = map.get(element);

        TreeNode root = new TreeNode(element);
        root.right = construct(postorder , mid+1 , right);
        root.left = construct(postorder , left , mid-1);

        return root ;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i=0 ; i<inorder.length ; i++){
            map.put(inorder[i] , i);
        }
        index = postorder.length - 1 ;

        return construct(postorder , 0 , inorder.length-1);    
    }
}