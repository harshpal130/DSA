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
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> map = new HashMap<>();
        Set<Integer>childSet = new HashSet<>();

        for(int[] vec: descriptions){
            int parent = vec[0];
            int child = vec[1];
            int isleft= vec[2];

            if(!map.containsKey(parent)){
                map.put(parent,new TreeNode(parent));
            }
            if(!map.containsKey(child)){
                map.put(child, new TreeNode(child));
            }
            if(isleft==1){
                map.get(parent).left = map.get(child);
            }else{
                map.get(parent).right = map.get(child);
            }
            childSet.add(child);
        }
        for(int[] v: descriptions){
            int parent = v[0];

            if(!childSet.contains(parent)){
                return map.get(parent);
            }
        }
        return null;
    }
}