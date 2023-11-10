import java.util.LinkedList;
import java.util.Queue;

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
 *  4  5
 * */
class Solution {
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;//如果不存在根节点，那么深度就是0
        }
        Queue<TreeNode> queue = new LinkedList<>();//队列
        queue.offer(root);//先将根节点压入队列尾部
        int depth = 0;//深度
        while (!queue.isEmpty()) {//队列为空，是循环的结束条件
            int size = queue.size();//队列中的元素，也是每一层的结点个数
            depth++;
            for (int i = 1; i <= size; i++) {
                TreeNode poll = queue.poll();//出栈
                if (poll.left == null && poll.right == null) {
                    return depth;
                }
                if (poll.left != null) {//如果存在左子节点，那么就入队
                    queue.offer(poll.left);
                }
                if (poll.right != null) {//如果存在右子节点，那么就入队
                    queue.offer(poll.right);
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4, null, null),
                        new TreeNode(5, null, null)),
                new TreeNode(3,
                        null,
                        null));
        Solution iterable = new Solution();
        System.out.println(iterable.minDepth(root));

    }
}