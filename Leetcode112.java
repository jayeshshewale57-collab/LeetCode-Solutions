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
    static boolean travers(TreeNode node,int count,int t){
        if(node == null)
        return false;

        count+=node.val;

        if((node.left==null && node.right==null)){
            return count==t;
        }

        if(travers(node.left,count,t)){
            return true;
        }

        if(travers(node.right,count,t)){
            return true;
        }
        return false;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return travers(root,0,targetSum);
    }
}