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
    public boolean isBalanced(TreeNode r) {
        if(r==null)
        return true;
       
    if(Math.abs(fxn(r.left)-fxn(r.right))>1)
    return false;
return isBalanced(r.left)&&isBalanced(r.right);
}
    int fxn(TreeNode n){
        if(n==null)
        return 0;
    return 1+Math.max(fxn(n.left),fxn(n.right));
    }
}