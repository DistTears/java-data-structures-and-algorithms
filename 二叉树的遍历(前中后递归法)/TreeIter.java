/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-07
 * Time: 16:49
 */
/*
 * 二叉树的三种递归遍历方法 - 1.前序(根左右) 2.中序(左根右) 3.后续(左右根)
 * ================================================================================
 * 实现递归遍历的思想：三种方法，只在于代码位置的不同，本质上没什么太大差距
 * ---首先，树有三个属性，1.值 2.左子树 3.右子树
 * ---其次，可以将递归的方法和打印树的值的代码的顺序进行改变达到三种方法的不同实现
 * ================================================================================
 * 前序 - 先打印根 再打印左子树 最后打印右子树
 * 中序 - 先打印左子树 再打印根 最后打印右子树
 * 后续 - 先打印左子树 再打印右子树 最后打印根
 * */
@SuppressWarnings("all")
public class TreeIter {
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
     * =========================================================================
     * 方法作用：前序遍历
     * 参数：要遍历树的根节点
     * return：无
     * 方法实现：先打印值，再进入左子树，最后进入右子树
     * */
    public void iterable1(TreeNode root) {
        if(root == null){
            return;
        }
        System.out.print(root.val + " ");
        iterable1(root.left);
        iterable1(root.right);
    }

    /*
     * =========================================================================
     * 方法作用：中序遍历
     * 参数：要遍历树的根节点
     * return：无
     * 方法实现：先进入左子树，再打印值，最后进入右子树
     * */
    public void iterable2(TreeNode root) {
        if(root == null){
            return;
        }
        iterable2(root.left);
        System.out.print(root.val + " ");
        iterable2(root.right);
    }

    /*
     * =========================================================================
     * 方法作用：后序遍历
     * 参数：要遍历树的根节点
     * return：无
     * 方法实现先进入左子树，再进入右子树，最后打印值
     * */
    public void iterable3(TreeNode root) {
        if(root == null){
            return;
        }
        iterable3(root.left);
        iterable3(root.right);
        System.out.print(root.val + " ");
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4, null, null),
                        new TreeNode(5, null, null)),
                new TreeNode(3,
                        new TreeNode(6, null, null),
                        new TreeNode(7, null, null)));
        TreeIter iter = new TreeIter();
        System.out.println("初始化树……");
        System.out.println("============================================================");
        System.out.print("前序遍历:");
        iter.iterable1(root);
        System.out.println();
        System.out.println("============================================================");
        System.out.print("中序遍历:");
        iter.iterable2(root);
        System.out.println();
        System.out.println("============================================================");
        System.out.print("后序遍历:");
        iter.iterable3(root);
        System.out.println();

    }
}
