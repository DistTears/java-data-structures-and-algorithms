/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-16
 * Time: 22:42
 */
/*
 * 方法作用：二叉搜索树的应用 - 求返回内的和 - 递归用法
 * =================================================================
 * 解题思路：
 * 1.首先，这题比较简单，我们可以根据中序遍历的值进行判断，符合条件就相加，但是这种方法
 * ---的时间复杂度较高，因此，在这里不使用这种简单的方法
 * ====================================================================
 * 2.上下界思想：我们可以使用上下界思想，从根节点开始向下遍历，如果该结点小于指定的下界，那么说明该结点的
 * ---左子树不可能符合条件，那么就深入递归右子树，处理右子树，将处理的结果返回
 * ---同理，如果该结点大于指定的上界，那么就说明该节点的右子树不可能符合条件，那么就深入递归左子树，处理左子树
 * ---并将处理的结果返回
 * ---最后，返回，从根节点开始递归的左子树，和右子树结果的和即可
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
     * 方法作用：查询二叉搜索树的结点在下界low，上界high范围内的总和
     * 参数1：二叉搜索树的根节点
     * 参数2：下界
     * 参数3：上界
     * return：处在上界和下界范围内的总和
     * 方法实现：
     * 2.上下界思想：我们可以使用上下界思想，从根节点开始向下遍历，如果该结点小于指定的下界，那么说明该结点的
     * ---左子树不可能符合条件，那么就深入递归右子树，处理右子树，将处理的结果返回
     * ---同理，如果该结点大于指定的上界，那么就说明该节点的右子树不可能符合条件，那么就深入递归左子树，处理左子树
     * ---并将处理的结果返回
     * ---最后，返回，从根节点开始递归的左子树，和右子树结果的和即可
     * */
    public int rangeSumBST(TreeNode root, int low, int high) {
        if (root == null) {
            //如果根节点为null，那么没有处在low，到high之间的结点
            return 0;
        }
        if (root.val < low) {
            //如果该结点小于指定的下界，那么说明该结点的
            //     * ---左子树不可能符合条件，那么就深入递归右子树，处理右子树，将处理的结果返回
            return rangeSumBST(root.right, low, high);
        }
        if (root.val > high) {
            //同理，如果该结点大于指定的上界，那么就说明该节点的右子树不可能符合条件，那么就深入递归左子树，处理左子树
            //     * ---并将处理的结果返回
            return rangeSumBST(root.left, low, high);
        }
        //最后，返回，从根结点相加，从根节点开始递归的左子树，和右子树结果的和即可
        return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);
    }
}
