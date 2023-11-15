import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-15
 * Time: 23:09
 */
/*
 * ====================================================================
 * 二叉搜索树的应用： - 判断二叉搜索树是否合法 - 来自leetcode98
 * -------------------------------------------------------------------
 * 实现的思路：根据二叉搜索树的特性我们可以知道，中序遍历下的二叉搜索树，是一个升序的序列
 * ---那么我们可以在中序遍历二叉搜索树，在处理值的时候，我们可以提取到前一个节点的值，
 * ---和当前节点的值进行比较，如果发现前一个结点比该结点大，那么直接返回false
 * ---最后，如果循环结束，依然没有return false，那么说明此二叉搜索树是合法的。
 * */

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    /*
     * =================================================================
     * 方法作用：查看给定的二叉搜索树是否合法
     * 参数：二叉搜索树的根节点
     * return：如果二叉搜索树合法，那么return true，否则，return false
     *  * 实现的思路：根据二叉搜索树的特性我们可以知道，中序遍历下的二叉搜索树，是一个升序的序列
     * ---那么我们可以在中序遍历二叉搜索树，在处理值的时候，我们可以提取到前一个节点的值，
     * ---和当前节点的值进行比较，如果发现前一个结点比该结点大，那么直接返回false
     * ---最后，如果循环结束，依然没有return false，那么说明此二叉搜索树是合法的。
     * */
    public boolean isValidBST(TreeNode root) {
        TreeNode curr = root;//根结点
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        long prev = Long.MIN_VALUE;//前一个结点
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;//先处理左子树
            } else {
                TreeNode pop = stack.pop();//当前的结点
                //处理值
                if (prev >= pop.val) {//如果降序，那么说明不合法
                    return false;
                }
                prev = pop.val;//如果正常，那么将该节点赋值给prev
                curr = pop.right;//处理右子树
            }
        }
        return true;
    }
}
