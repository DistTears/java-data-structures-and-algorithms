/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-10
 * Time: 22:54
 */
/*
 * 二叉树的应用 - 翻转二叉树的实现 - 原题来自leetcode144题
 * ======================================================================================
 * 翻转二叉树实现的思路:
 * 首先，看图  1
 *          2  3
 *         4 56 7
 * 将其翻转后九四
 *           1
 *         3   2
 *        7 6 5 4
 * 由图可知，我们可以直到翻转二叉树的实现就是把除了根结点以外的所有的子结点，将其进行交换位置即可
 * ----------------------------------------------------------------------------------------
 * 那么我们就可以使用递归去实现该翻转二叉树:
 * 1.首先，我们先将传入的根节点的左子结点和右子节点进行交换位置
 * 2.然后，再调用递归，传入根节点的左子节点，和右子节点，分别作为根节点，并将其左子节点和右子节点交换位置即可
 * 3.要注意的是，如果传入的根节点为null，那么说明递归结束，交完完成，并在调用完递归方法后，直接返回根节点即可
 * */

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}

class Solution {
    public TreeNode mirrorTree(TreeNode root) {
        reverseTree(root);
        return root;
    }

    /*
     * 递归翻转二叉树
     * */
    private void reverseTree(TreeNode root) {
        if (root == null) {
            return;
        }
        TreeNode t = root.left;
        root.left = root.right;
        root.right = t;
        reverseTree(root.left);
        reverseTree(root.right);
    }
}
