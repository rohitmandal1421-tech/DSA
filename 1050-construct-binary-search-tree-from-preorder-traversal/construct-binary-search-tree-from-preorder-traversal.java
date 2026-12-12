class Solution {
    int i = 0;
    public TreeNode bstFromPreorder(int[] preorder) {
        return build(preorder,Integer.MAX_VALUE);
    }
    private TreeNode build(int[] preorder,int upperBound){
        if(i==preorder.length || preorder[i]>upperBound){
            return null;
        }
        TreeNode root = new TreeNode(preorder[i++]);
        root.left = build(preorder,root.val);
        root.right = build(preorder,upperBound);
        return root;
    }
}