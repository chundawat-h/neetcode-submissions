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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length ==0) return null;
        return helperTree(inorder , preorder);
    }
    public TreeNode helperTree( int[] inorder ,int[] preorder){
        if(inorder.length == 1)
        return new TreeNode(preorder[0]);
        if(inorder.length == 0) return null;
        TreeNode root = new TreeNode(preorder[0]);
        int index = 0;
        for(int i=0 ; i < inorder.length ; i++){
            if(inorder[i]==root.val){
                index = i;
            }
        }
        root.left = helperTree(Arrays.copyOfRange(inorder ,0,index),Arrays.copyOfRange(preorder ,1,index+1));
        root.right = helperTree(Arrays.copyOfRange(inorder , index+1,inorder.length),Arrays.copyOfRange(preorder , index+1,preorder.length));
        return root;
    }
}
