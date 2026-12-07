class Solution {
int ans=0;
public int diameterOfBinaryTree(TreeNode r) {
        fxn(r);
    return ans;
}
int fxn(TreeNode n) {
        if(n==null)return 0;
        int l=fxn(n.left),
        r=fxn(n.right);
        ans=Math.max(ans,l+r);
    return 1+Math.max(l,r);
    }
}