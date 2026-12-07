class Solution {
public List<Integer> inorderTraversal(TreeNode r) {
    List<Integer> res=new ArrayList<>();
        dfs(r,res);
        return res;
}
void dfs(TreeNode n,List<Integer> res) {
        if(n==null)
            return;
        dfs(n.left,res);
        res.add(n.val);
        dfs(n.right,res);
}
}