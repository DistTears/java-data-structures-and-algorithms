/*
 * 二叉树的最大深度 - 原题来自leetcode104
 * ====================================================
 * 求二叉树最小深度的思路： - 递归
 * 首先看图 1       1         1
 *       2  2    2  2
 *                    4
 * --------------------------------------
 * 根据上面的图可知道，
 * ---1.首先，如果结点为null，那么返回0，说明此时的深度为0
 * ---2.其次，深入递归去找根节点左子树的深度
 * ---3.然后，深入递归去找根节点右子树的深度
 * ---4.并且，要注意的是:(关于最小深度，我们不能把根节点作为最小深度来算，这里的最小深度的意思是，除去根节点以外的最小深度
 * ---并且不能为0)
 * ---5.根据注意点可知，如果发现某个子树的最小深度为0，那么该树的最小深度就只能是另一颗子树的深度+1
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
    public int minDepth(TreeNode root) {
        return check(root);//递归方法
    }

    /*
     * 递归
     * */
    private int check(TreeNode root) {
        if (root == null) {
            return 0;//首先如果结点时null，那么此时就返回0
        }
        int d1 = check(root.left);//递归找左子树的深度
        int d2 = check(root.right);//递归找右子树的深度
        if (d1 == 0) {
            return d2 + 1;//如果左子树的深度为0，那么就返回另一棵树的深度+1
        }
        if (d2 == 0) {
            return d1 + 1;//如果右子树的深度为0，那么就返回另一棵树的深度+1
        }
        return Math.max(d1, d2) + 1;//如果两个树都存在，那么就返回最小深度的那颗+1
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
        System.out.println(iterable.minDepth(root));

    }
}