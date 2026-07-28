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
    public int maxPathSum(TreeNode root) {
        int[] maxval={Integer.MIN_VALUE};
        maxsum(root,maxval);
        return maxval[0];
    }

    public int maxsum(TreeNode root, int[]maxval)
    {
        if(root==null)
        {
            return 0;
        }
        int left=Math.max(0,maxsum(root.left,maxval));
        int right=Math.max(0,maxsum(root.right,maxval));
        maxval[0]=Math.max(maxval[0],left+right+root.val);
        return Math.max(left,right)+root.val;
    }
}
