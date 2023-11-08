/*
 * 二叉树的最大深度 - 原题来自leetcode104
 * ====================================================
 * 求二叉树最大深度的思路： - 递归
 * 首先看图 1       1         1
 *       2  2    2  2
 *                    4
 * --------------------------------------
 * 根据上面图可知，我们在递归里可以判断：
 * 1.如果根节点为null，那么深度返回0
 * 2.如果遇到叶子节点(没有孩子的结点)，那么深度返回1
 * 3.最后，递归返回，左子树的深度，和右子树的深度，最后+1是根节点的深度
 * */
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
/*
*      1
*    2   3
*  4  5 6  7
* */
class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4, null, null),
                        new TreeNode(5, null, null)),
                new TreeNode(3,
                        new TreeNode(6, null, null),
                        new TreeNode(7, null, null)));
        Solution iterable = new Solution();
        System.out.println(iterable.maxDepth(root));

    }
}