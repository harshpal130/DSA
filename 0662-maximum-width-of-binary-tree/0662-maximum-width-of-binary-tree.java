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
    public static class Pair{
        TreeNode node;
        long index;

        Pair(TreeNode node, long index){
            this.node = node;
            this.index = index;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        Deque<Pair>q = new ArrayDeque<>();
        q.offer(new Pair(root,0L));

        int maxWidth =0;
        while(!q.isEmpty()){
            int n = q.size();
            long left = q.peekFirst().index;
            long right = q.peekLast().index;
            maxWidth = Math.max(maxWidth,(int)(right-left+1));

            for(int i =0;i<n;i++){
                Pair current = q.pollFirst();
                TreeNode currnode = current.node;
                long idx = current.index-left;
                if(currnode.left!=null){
                    q.offer(new Pair(currnode.left,2*idx+1));
                }
                if(currnode.right!=null){
                    q.offer(new Pair(currnode.right,2*idx+2));
                }
            }
        }
        return maxWidth;
        
    }
}