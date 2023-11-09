import java.util.LinkedList;
import java.util.Map;

/*
 * 二叉树的最大深度 - 原题来自leetcode104
 * ====================================================
 * 后序遍历求二叉树最大深度的思路：
 * 1.因为后序遍历二叉树的时候，会先遍历左子树，然后遍历右子树，最后打印根节点，而且，每次遍历一颗树的时候
 * ---stack都会将结点压入栈，并在符合条件的时候，进行弹出，那么由此可知，只需找到stack处于最大值的时候，
 * ---此时，就是二叉树的最大深度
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
        TreeNode curr = root;//根节点
        TreeNode pop = null;//上一次弹出的结点
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        int max = 0;//深度
        while (curr != null || !stack.isEmpty()) {
            TreeNode peek = stack.peek();//栈的栈顶元素
            if (curr != null) {//如果当前结点不为null，那么就压入栈
                stack.push(curr);
                int size = stack.size();
                max = Math.max(size, max);
                curr = curr.left;//压入栈后，继续深入该结点的左子节点
            } else {//如果结点为null，那么说明，已经遍历到该层子树的最后一个结点，开始出栈
                if (peek.right == null || peek.right == pop) {
                    //如果此时栈顶元素没有头节点，或者上一次出栈的元素正好是栈顶元素的右子节点，那么说明右子树也被遍历完毕
                    pop = stack.pop();//出栈
                } else {
                    //如果存在右子节点，那么就深入右子节点
                    curr = peek.right;
                }

            }
        }
        return max;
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