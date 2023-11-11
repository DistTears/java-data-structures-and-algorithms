import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-11
 * Time: 23:00
 */
/*
 * 二叉树的应用 - 中后序序列建树 - 递归
 * ========================================================================
 * 因为，前面已经学习了前中序序列的建树，那么中后序序列的遍历就会变得非常简单，
 * 差别仅仅在于前序序列的首元素是树的根节点，而后序序列的尾结点是树的根节点，
 * 这样，我们就可以将其中的代码进行更改即可
 * ------------------------------------------------------------------------
 * 1.每次创建树的根节点要从后序序列的尾元素提取
 * 2.分割左子树中序和后序序列，和右子树中序和后序序列的范围要进行更改
 *
 * */
/*
 * 树的结点类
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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder.length == 0) {//当序列不可再分，此时递归终止
            //因为后序序列和中序序列的长度一定是相同的，那么后序序列长度为0，中序序列长度也一定为0
            return null;
        }
        int rootValue = postorder[postorder.length - 1];//后序序列的尾元素是树的根节点
        TreeNode root = new TreeNode(rootValue);//创建树的根节点
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == rootValue) {//去中序序列中找到树的根节点
                //如果找到了，那么开始分割根结点的左子树和右子树的中后序列，并深入递归
                int[] postLeft = Arrays.copyOfRange(postorder, 0, i);//左子树后序序列
                int[] postright = Arrays.copyOfRange(postorder, i, postorder.length - 1);//右子树后序序列
                int[] inLeft = Arrays.copyOfRange(inorder, 0, i);//左子树的中序遍历
                int[] inright = Arrays.copyOfRange(inorder, i + 1, inorder.length);//右子树的中序遍历
                root.left = buildTree(inLeft, postLeft);//递归处理左子树
                root.right = buildTree(inright, postright);//递归处理右子树
                break;//减少遍历，优化时间
            }
        }
        return root;//并返回根节点
    }
}
