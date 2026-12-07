class Solution {
public List<Integer> postorderTraversal(TreeNode r) {
List<Integer> res=new ArrayList<>();
    dfs(r,res);
    return res;
}
void dfs(TreeNode n,List<Integer> res) {
    if(n==null)
        return;
    dfs(n.left,res);
    dfs(n.right,res);
    res.add(n.val);
    }
}