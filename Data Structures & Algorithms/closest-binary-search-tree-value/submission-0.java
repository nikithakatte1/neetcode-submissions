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
    public int closestValue(TreeNode root, double target) {
        int minValue = root.val;
        TreeNode curr = root;
        
        while (curr != null) {
            double currDiff = Math.abs(curr.val - target);
            double minDiff = Math.abs(minValue - target);
            if (currDiff < minDiff || (currDiff == minDiff && curr.val < minValue)) {
                minValue = curr.val;
            }
            if (target < curr.val) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return minValue;
    }
}