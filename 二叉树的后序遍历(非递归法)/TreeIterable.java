import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-07
 * Time: 18:42
 */
/*
 * 二叉树的后序遍历 - 非递归法
 * =====================================================
 * 二叉树后序遍历的思路：
 * 1.后序遍历的大体思路也和前序遍历一致，不过因为后序遍历要首先遍历左子树，再遍历右子树，最后遍历根节点
 * ---所以，需要进行一些特定的修改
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
     * ---前提：
     * 1.需要一个栈空间，用来返回走过的路径(为什么要返回走过的路径？因为根左右，当遍历完左子树的时候，下一步要去遍历右子树
     * ---当然要回到原根节点的路径上，从而去找右子树)
     * ---1.首先，我们要循环进行该遍历操作，循环的条件就是当前的结点为null或者栈空间不为空的时候，终止循环
     * ---2.然后，在循环中，要进行判断，如果该结点不为空，那么就打印该结点，并将该节点压入栈，并该结点为该节点的左子节点
     * ------如果该节点为空，那么就说明左子节点已经遍历结束，那么就开始弹栈，并更新为弹栈的右子节点
     * ---3.最后，当遍历完右子树，的时候，当前节点为null，而且栈空间为空，此时说明前序遍历结束
     * */
    public void iterable1(TreeNode root) {
        TreeNode pop = null;
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间，用来存储走过的节点
        while (root != null || !stack.isEmpty()) {
            if (root != null) {//root不为null，的时候，说明还有左子节点，就继续左遍历
                stack.push(root);
                root = root.left;
            } else {//否则，那么就说明左子节点都遍历完毕，开始遍历右子节点
                TreeNode peek = stack.peek();//栈顶元素
                if (peek.right == null || peek.right == pop) {
                    pop = stack.pop();//开始出栈
                    System.out.print(pop.val + " ");
                } else {
                    root = peek.right;//并将其更新为右子节点
                }
            }
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4, null, null),
                        new TreeNode(5, null, null)),
                new TreeNode(3,
                        new TreeNode(6, null, null),
                        new TreeNode(7, null, null)));
        TreeIterable iterable = new TreeIterable();
        iterable.iterable1(root);

    }
}

