/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-16
 * Time: 23:09
 */

/*
 * 方法作用：二叉搜索树的应用 - 根据前序序列建二叉搜索树 - 来自leetcode1008
 * ======================================================================
 * 解题思路：由于二叉搜索树的特性可知(任意结点的左子树都比该节点小，右子树都比该结点大) - 递归实现
 * //在递归中
 * ---1.首先，如果当前的结点为null，那么直接将使用val创建该结点
 * ---2.然后，如果val小于当前结点的值，那么将递归深入创建该节点并作为当前结点的左子结点
 * ---3.其次，如果val大于当前结点的值，那么将递归深入创建该结点并作为当前结点的右子结点
 * ---4.最后返回根结点即可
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
     * 方法作用：根据给定的前序序列建立二叉搜索树
     * 参数：给定的前序序列
     * return：二叉搜索树的根节点
     * */
    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = new TreeNode(preorder[0]);//先用第一个元素建立根结点
        for (int i = 1; i < preorder.length; i++) {
            int val = preorder[i];
            insert(root, val);
        }
        return root;
    }

    /*
    方法作用：递归实现前序序列建立二叉搜索树
    参数1：树的根节点
    参数2：要插入的值
    return：返回树的根节点
    * 方法实现：
     ---1.首先，如果当前的结点为null，那么直接将使用val创建该结点
     ---2.然后，如果val小于当前结点的值，那么将递归深入创建该节点并作为当前结点的左子结点
     ---3.其次，如果val大于当前结点的值，那么将递归深入创建该结点并作为当前结点的右子结点
     ---4.最后返回根结点即可
    * */
    private TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            //首先，如果当前的结点为null，那么直接将使用val创建该结点
            return new TreeNode(val);
        }
        if (val < root.val) {
            //然后，如果val小于当前结点的值，那么将递归深入创建该节点并作为当前结点的左子结点
            root.left = insert(root.left, val);
        }
        if (val > root.val) {
            //其次，如果val大于当前结点的值，那么将递归深入创建该结点并作为当前结点的右子结点
            root.right = insert(root.right, val);
        }
        return root;
    }
}
