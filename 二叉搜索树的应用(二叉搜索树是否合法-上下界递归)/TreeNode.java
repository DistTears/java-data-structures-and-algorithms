/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-16
 * Time: 11:25
 */
/*
 * 二叉搜索树的应用 - 验证二叉搜索树的合法性 - 上下界的递归 来自leetcode98
 * ========================================================
 * 算法思想：使用上下界的递归思想，来进行解决，那么什么是上下界的思想呢？
 * 例如：如图所示：
 *                          4
 *                        2   6
 *                      1  3 5
 * 先来看根节点4的上下界，它可以是任意的值，那么下界就是-负无穷，上界就是正无穷
 * ---然后再看2这个结点，因为这个结点的值一定比根节点小，所以它的上界是4，下界就是-无穷
 * ---再看6这个结点，因为这个结点的值一定比根节点大，所以，它的上界是正无穷，下界就是4
 * =========================================================================
 * 所以，根据以上思想，我们可以使用递归来处理这个问题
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
     * 方法作用：验证二叉搜索树是否合法
     * */
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    /*
     * =====================================================================
     * 方法作用：递归验证该给定的二叉搜索树是否合法
     * 参数1：给定的二叉搜索树的根节点
     * 参数2：该结点的下界
     * 参数3：该结点的上界
     * return：如果符合二叉搜索树那么就return true，否则，return false
     * 方法实现：首先，因为要从根节点出发对左子树和右子树进行一个一个的判断，所以
     * ---在这里使用的是二叉树的前序遍历的方法：
     * 1.首先，如果根节点就是null，那么直接return true，
     * 2.然后，前序遍历先处理二叉树的根节点，也就是先处理值，将值和min和max进行比较，如果不在范围内，则return false
     * 3.其次，开始进行左子树的遍历，并记录返回值，因为只有左子树和右子树同时满足条件才说明该二叉搜索树合法
     * 4.然后，开始进行右子树的遍历，并记录返回值，因为只有左子树和右子树同时满足条件才说明该二叉搜索树合法
     * 5.最后，返回左子树和右子树&&下的值
     * */
    private boolean isValid(TreeNode root, long min, long max) {
        if (root == null) {
            //首先，如果根节点就是null，那么直接return true，
            return true;
        }
        if (root.val <= min || root.val >= max) {
            //然后，前序遍历先处理二叉树的根节点，也就是先处理值，将值和min和max进行比较，如果不在范围内，则return false
            return false;
        }
        //开始进行左子树的遍历，并记录返回值，因为只有左子树和右子树同时满足条件才说明该二叉搜索树合法
        //开始进行右子树的遍历，并记录返回值，因为只有左子树和右子树同时满足条件才说明该二叉搜索树合法
        return isValid(root.left, min, root.val) && isValid(root.right, root.val, max);
    }
}
