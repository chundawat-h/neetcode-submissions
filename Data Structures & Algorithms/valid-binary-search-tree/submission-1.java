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
    public boolean isValidBST(TreeNode root) {
        List<Integer> arr = new ArrayList<>();
        inorder(root,arr);
        List<Integer> sortedList = new ArrayList<>(arr);
        Collections.sort(sortedList);
        return sortedList.equals(arr)&& (new HashSet<Integer>(sortedList)).size()==arr.size();
    }
    public  void inorder(TreeNode root , List<Integer> arr){
        if (root==null){
            return;
        }
        inorder(root.left,arr);
        arr.add(root.val);
        inorder(root.right,arr);
    }
}
