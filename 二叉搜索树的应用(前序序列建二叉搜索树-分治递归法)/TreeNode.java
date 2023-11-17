/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-17
 * Time: 10:56
 */

/*
 * 二叉搜索树的应用 - 前序序列建立二叉搜索树 - 分治递归法
 * ============================================================
 * 什么是分治法？分治就是分而治之，将一个问题转化为多个容易解决的小问题，很类似于递归
 * =========================================================================
 * 例如：有一个前序序列：4 2 1 3 6 7
 * ---因为是前序序列，而且由二叉搜索树的特性可知：
 * ---从4-7这个序列中的根节点是4 左子树是2 1 3 右子树是6 7
 * ---从2-3这个序列中可知根节点是2 左子树是1 右子树是3
 * ---从6-7这个序列中可知根节点是6 左子树是null，右子树是7
 * ---------------------------------------------------------------
 * 那么由上可知，我们就可以使用递归将该问题解决
 *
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
    public TreeNode bstFromPreorder(int[] preorder) {
        return insert(preorder, 0, preorder.length - 1);
    }

    /*
    ======================================================================
     * 方法作用：根据给定的前序序列的数组，使用分治递归法建立二叉搜索树
     * 参数1：给定的前序序列的数组
       参数2：建树的结点的起始位置
       参数3：建树的结点的结束位置
       return：最终建立好的二叉搜索树的根节点
       方法实现：
       1.首先，递归终止的条件就是当所有的结点都插入完毕，范围内不再具有结点(start>end)的时候
       2.从index = start+1的位置开始查询，直到找到比根节点大的结点的位置
       ---那么start+1 ~ index-1就是根节点的左子树，将该节点深入递归，并返回建立子树的子根节点，与根结点建立关系
       ---那么index ~ end就是根节点的右子树，将该结点深入递归，并返回建立子树的子根节点，与根节点建立关系
       3.最后，返回根节点即可
     * */
    private TreeNode insert(int[] preorder, int start, int end) {
        if (start > end) {
            //首先，递归终止的条件就是当所有的结点都插入完毕，范围内不再具有结点(start>end)的时候
            return null;
        }
        TreeNode root = new TreeNode(preorder[start]);//建立根节点
        int index = start + 1;
        //从index = start+1的位置开始查询，直到找到比根节点大的结点的位置
        while (index <= end) {
            if (preorder[index] > preorder[start]) {
                break;
            }
            index++;
        }
        //那么start+1 ~ index-1就是根节点的左子树，将该节点深入递归，并返回建立子树的子根节点，与根结点建立关系
        root.left = insert(preorder, start + 1, index - 1);
        root.right = insert(preorder, index, end);
        return root;
    }
}