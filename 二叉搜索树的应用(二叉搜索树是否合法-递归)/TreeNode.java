/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-16
 * Time: 11:25
 */
/*
 * 二叉搜索树的应用 - 验证二叉搜索树的合法性 - 递归 来自leetcode98
 * ========================================================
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
    long prev = Long.MIN_VALUE;//前一个结点

    /*
    ======================================================================================
     * 方法作用：验证给定的二叉搜索树是否合法
          参数：要检测验证的二叉搜索树的根节点
          return：如果符合验证则return true，否则，return false
          方法实现:根据二叉搜索树的中序遍历对此方法进行实现：
          1.首先，判断根节点是否为null，如果根节点为null，那么该二叉搜索树符合要求
          2.中序遍历，深入递归去处理左子节点，并提取返回值，因为，必须左子树和右子树同时符合要求，该二叉搜索树
          ---才验证成功
          3.开始处理值，如果prev变量(前一个结点)比当前结点大或者等于，那么return false，说明已经出现不符合的情况
          ---然后返回到深入递归调用的地方
          4.如果，前一个结点小于当前结点，那么就将当前结点重新赋值前一个结点，并开始深入递归右子树，并提取除右子树
          ---的中序遍历结果
          5.最后，只有当左子树和右子树都符合二叉搜索树的特性的时候，才说明该二叉搜索树符合要求
     * */
    public boolean isValidBST(TreeNode root) {
        if (root == null) {//如果
            return true;
        }

        boolean a = isValidBST(root.left);//先处理左子树
        //处理值
        if (prev >= root.val) {//如果发现前一个结点大于当前结点，那么不符合二叉搜索树的特性
            return false;
        }
        prev = root.val;//否则赋值
        boolean b = isValidBST(root.right);//处理右子树
        return a && b;
    }

    /*
     * 递归版二叉搜索树的优化
     * 优化方向：
     * 1.因为，当出现了前一个结点比当前结点大或等于的情况，那么就不应该再向后继续递归深入验证了，
     * ---在这里就已经说明该二叉搜索树并不符合要求，这样的话我们就可以优化时间。
     * */
    public boolean isValidBST1(TreeNode root) {
        if (root == null) {//如果
            return true;
        }

        boolean a = isValidBST(root.left);//先处理左子树
        if (!a) {
            return false;
        }
        //处理值
        if (prev >= root.val) {//如果发现前一个结点大于当前结点，那么不符合二叉搜索树的特性
            return false;
        }
        prev = root.val;//否则赋值
        return isValidBST(root.right);//处理右子树
    }
}
