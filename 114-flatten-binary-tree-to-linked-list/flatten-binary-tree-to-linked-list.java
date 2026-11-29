class Solution {
    public void flatten(TreeNode root) {
        TreeNode curr = root;

        while(curr!=null){

            if(curr.left!=null){
        TreeNode temp = curr.right;
        curr.right = curr.left;
        curr.left = null;

        TreeNode rightMost = getRightMost(curr.right);

        rightMost.right = temp;
        }
        curr = curr.right;
        }
    }


    private TreeNode getRightMost(TreeNode root){
        while(root.right!=null)
          root = root.right;
        
        return root;
    }
}