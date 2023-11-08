







/*
 *二叉树的应用 - 对称二叉树 - 原题来自leetcode101题目
 * ===========================================================
 * 对称二叉树的实现思路：
 * 首先看图：               1
 *                       2  2
 *                      3 44 3
 * 从根节点切开，两边对应相等的结点，就是对称二叉树
 * 所以：实现对称二叉树的根本思想就是递归，递归处理查看左子节点的左子节点是否和右子结点的右子节点相同，左子结点的右子节点
 * ---和右子节点的左子结点是否相同。
 * 1.首先，第一步我们先处理特殊情况，
 * (1).当只有一个根节点的时候(根节点的左子节点为null，右子节点也为null)，对称
 * (2).在(1)的基础上，当左子节点和右子节点任意一个为null的时候，说明一定是不对称的
 * (3).当两个结点的值不相同的时候，说明一定是不对称的
 * ---当处理完上面的特殊情况的时候，就可以通过递归调用(左子节点的左子节点和右子结点的右子节点相同，左子结点的右子节点
 * ---和右子节点的左子结点相同。)则说明对称
 * */

//树的结点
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

class Solution {
    public boolean isSymmetric(TreeNode root) {
        return check(root.left, root.right);
    }

    /*
     * 方法作用：递归方法 - 判断给定的树是否是对称二叉树
     * 参数1：根节点的左子节点
     * 参数2：根节点的右子节点
     * return：boolean数据类型
     * */
    private boolean check(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }
        if (left.val != right.val) {
            return false;
        }
        return check(left.left, right.right) && check(left.right, right.left);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3, null, null),
                        new TreeNode(4, null, null)),
                new TreeNode(2,
                        new TreeNode(4, null, null),
                        new TreeNode(4, null, null)));
        Solution iterable = new Solution();
        System.out.println(iterable.isSymmetric(root));

    }
}