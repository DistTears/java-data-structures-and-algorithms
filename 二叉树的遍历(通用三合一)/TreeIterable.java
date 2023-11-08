import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-08
 * Time: 21:35
 */
/*
 * 二叉树的遍历 - 三合一方法
 * =====================================================================
 * 关于前序遍历的代码实现思路：
 * ---前序遍历：因为遍历的顺序是根左右，所以，从根节点出发，先遍历左子节点，然后遍历右子节点
 * ---当节点不为null的时候，说明左子节点尚未遍历完，那么在将节点压入栈之前，将节点进行打印
 * ---然后，继续深入遍历左子节点
 * ---当节点为null的时候，说明左子节点已经遍历结束，那么开始更新为右子节点，压入栈，并进行打印，然后查看当前
 * ---右子节点的左子节点是否存在，存在则压入栈后打印，不存在则开始继续出栈找右子节点
 * ======================================================================================
 * 关于中序遍历代码的实现思路：
 * ----中序遍历：因为遍历的顺序是左根右，所以，不能再像前序遍历那样，压栈后立马打印出其节点的值
 * ---而是，当从根节点出发，向左子节点深入的时候，当遇到节点为null，说明此处的左子节点已经遍历完毕
 * ---那么，此时将栈顶结点进行打印其值，并让其出栈，
 * ---直到出现右子结点的时候，并开始处理右子节点的时候，开始将右子结点进行打印即可
 * ========================================================================================
 * 关于后序遍历代码的实现思路：
 * ---后序遍历：因为遍历的顺序是左右根，所以，只有在当发现右子节点为null的时候，此时出栈，并打印出栈元素的结点
 * ---如果，发现上次出栈的元素恰好是栈顶元素的右子节点的时候，说明，该栈顶元素的左右子树都遍历完毕，那么就将该结点出栈
 * ---并打印其值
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
     * 遍历三合一
     * */
    public void iterable1(TreeNode root) {
        TreeNode pop = null; //栈顶元素
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        while (root != null || !stack.isEmpty()) {
            TreeNode peek = stack.peek();//查看栈顶元素
            if (root != null) {//如果结点不是null，那么就在压栈之前打印结点，此处是前序遍历
                stack.push(root);//压栈
                System.out.println("前序:" + root.val);
                root = root.left;//深入左子节点
            } else {
                if (peek.right == null) {//如果没有右结点，那么就先打印该结点的值，这是中序遍历
                    //出栈后，再打印出栈元素的值，这是后序遍历
                    System.out.println("中序:" + peek.val);
                    //出栈
                    pop = stack.pop();
                    System.out.println("后序:" + pop.val);
                } else if (peek.right == pop) {//让前一次出栈的元素是现在栈顶元素的右子结点的时候，说明左右子树都遍历完毕，
                    //这个时候，打印出栈的元素，这是后序遍历
                    pop = stack.pop();
                    System.out.println("后序:" + pop.val);
                } else {//最后，当右子节点不是null的时候，也不是上次出栈元素的父节点，那么就处理右子节点
                    //变处理右子节点，边打印结点，这是中序遍历
                    System.out.println("中序:" + peek.val);
                    root = peek.right;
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
