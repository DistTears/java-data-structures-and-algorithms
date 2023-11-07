/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-07
 * Time: 18:42
 */
/*
 * 二叉树的前序遍历 - 非递归法
 * =====================================================
 * 二叉树前序遍历的思路：
 * 1.首先，要循环的进行该遍历，
 * */
@SuppressWarnings("all")
public class TreeIterable {
    /*
     * =============================================================================
     * 类的作用：树的各个结点
     * 属性：1.结点的值 2.结点的左子节点 3.结点的右子节点
     * */
    static class TreeNode {
        int val;//值
        TreeNode left;//左子节点
        TreeNode right;//右子节点

        //构造方法初始化二叉树
        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    /*
     * ==================================================================================
     * 方法作用：前序遍历 - 使用非递归写法
     * 参数：树的根节点
     * return：无
     * 方法实现：
     * 1.首先，
     * */
    public void iterable1(TreeNode root) {

    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4, null, null),
                        new TreeNode(5, null, null)),
                new TreeNode(3,
                        new TreeNode(6, null, null),
                        new TreeNode(7, null, null)));

    }
}

