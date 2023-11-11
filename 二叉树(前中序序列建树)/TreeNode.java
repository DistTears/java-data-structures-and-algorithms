import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-11
 * Time: 23:00
 */
/*
 * 二叉树的应用 - 前中序序列建树 - 递归
 * ========================================================================
 * 首先，我们先观察:
 * 前序序列：preOrder = {1，2，4，3，6，7}
 * 中序序列：inOrder = {4，2，1，6，3，7}
 * 由上述的前中序列我们可以得到的树是：
 *           1
 *         2   3
 *       4   6   7
 * -------------------------------------------------------------------------
 * 那么，由上述我们可以直到，使用递归将前中序列进行建树是最明智的选择：
 * 1.首先，前序遍历的特点是 根左右，所以，前序序列的第一个元素，就是树的根节点，但是不能推断出根节点的左右子树
 * 2.然后，我们已知了根节点，那么中序遍历的特点是左根右，那么在已知根的情况下，可以根的左边就是左子树，右边就是右子树
 * ---上面的，由前序可知根结点是1，由中序遍历可知，根节点的左子树是{2，4}，根节点的右子树是{3，6，7}
 * 3.然后再递归深入前序序列是{2，4}，中序序列是{4，2}，作为新的参数进行建树，并把返回值，作为根节点的左子树
 * ---递归深度前序序列是{3，6，7}，中序序列是{6，3，7}，作为新的参数进行建树，并把返回值作为根节点的右子树
 * 4.最后，递归终止的条件就是原序列不可再分，也就是新的参数的数组长度都为0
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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length == 0) {//当序列不可再分，此时递归终止
            //因为前序序列和中序序列的长度一定是相同的，那么前序序列长度为0，中序序列长度也一定为0
            return null;
        }
        int rootValue = preorder[0];//前序序列的首元素是树的根节点
        TreeNode root = new TreeNode(rootValue);//创建树的根节点
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == rootValue) {//去中序序列中找到树的根节点
                //如果找到了，那么开始分割根结点的左子树和右子树的前中序列，并深入递归
                int[] prevLeft = Arrays.copyOfRange(preorder, 1, i + 1);//左子树前序序列
                int[] prevright = Arrays.copyOfRange(preorder, i + 1, preorder.length);//右子树前序序列
                int[] inLeft = Arrays.copyOfRange(inorder, 0, i);//左子树的中序遍历
                int[] inright = Arrays.copyOfRange(inorder, i + 1, inorder.length);//右子树的中序遍历
                root.left = buildTree(prevLeft, inLeft);//递归处理左子树
                root.right = buildTree(prevright, inright);//递归处理右子树
                break;//减少遍历，优化时间
            }
        }
        return root;//并返回根节点
    }
}
