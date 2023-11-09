import java.util.LinkedList;
import java.util.Queue;

/*
 * 二叉树的最大深度 - 原题来自leetcode104
 * ====================================================
 * 求二叉树最大深度的思路： - 层序遍历
 * ---我们在之前实现过二叉树的层序遍历，可以按照层级关系遍历出二叉树中国每一层的结点，那么我们
 * ---在这里就可以根据这一特性，按照层序遍历的层级就是二叉树的最大深度。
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
            return 0;//如果不存在根节点，那么深度就是0
        }
        Queue<TreeNode> queue = new LinkedList<>();//队列
        queue.offer(root);//先将根节点压入队列尾部
        int depth = 0;//深度
        while (!queue.isEmpty()) {//队列为空，是循环的结束条件
            int size = queue.size();//队列中的元素，也是每一层的结点个数
            for (int i = 1; i <= size; i++) {
                TreeNode poll = queue.poll();//出栈
                if (poll.left != null) {//如果存在左子节点，那么就入队
                    queue.offer(poll.left);
                }
                if (poll.right != null) {//如果存在右子节点，那么就入队
                    queue.offer(poll.right);
                }
            }
            depth++;
        }
        return depth;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4,
                                new TreeNode(2, null, null), null),
                        new TreeNode(5, null, null)),
                new TreeNode(3,
                        new TreeNode(6, null, null),
                        new TreeNode(7, null, null)));
        Solution iterable = new Solution();
        System.out.println(iterable.maxDepth(root));

    }
}