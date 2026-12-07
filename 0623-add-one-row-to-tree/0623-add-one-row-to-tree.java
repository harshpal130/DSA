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
    TreeNode add(TreeNode root, int val,int depth,int curr){
        if(root==null){
            return null;
        }
        if(curr==depth-1){
            TreeNode temp = root.left;
            TreeNode temp2 = root.right;
            TreeNode newNode = new TreeNode(val);
            TreeNode newNode2 = new TreeNode(val);
            root.left=newNode;
            newNode.left= temp;
            root.right=newNode2;
            newNode2.right= temp2;
        }
        add(root.left,val,depth,curr+1);
        add(root.right,val,depth,curr+1);

        return root;
    }
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if(depth==1){
            TreeNode newRoot = new TreeNode(val);
            newRoot.left=root;
            return newRoot;
        }
        int curr = 1;
        return  add(root,val,depth,curr);
        
    }
}