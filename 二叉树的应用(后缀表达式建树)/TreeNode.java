import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-10
 * Time: 23:25
 */
/*
 * 二叉树的应用 - 后缀表达式如何建树
 * =========================================================================
 * 首先，观看一个例子：后缀表达式为 21-3* 中缀表达式就是(2-1)*3
 * 由上述后缀表达式得出的二叉树是： *
 *                           -  3
 *                         2  1
 * ------------------------------------------------
 * 所以，由图可知，我们可以得到后缀表达式的建树规则:
 * 1.首先，如果遇到的是数字，那么就将其压入栈中
 * 2.否则，那么就是遇到的运算符，那么就出栈两个元素，最为该运算符的两个子节点，并将该运算符也压入栈中
 * 3.最后，当树构建成功的时候，栈中还剩下一个该树的根节点，使用peek()方法，返回该根节点即可
 * */
/*
==========================================================================
* 树的结点类
* */
public class TreeNode {
    String val;//值
    TreeNode left;//左子节点
    TreeNode right;//右子节点

    /*
     * 用值创建对象的构造方法
     * */
    public TreeNode(String val) {
        this.val = val;
    }

    /*
     * 使用全部属性创建对象的构造方法
     * */
    public TreeNode(String val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    /*
     * 方法作用：根据传入的后缀表达式数组进行建树
     * 参数：后缀表达式的数组
     * return：返回创建树的根节点
     * */
    public TreeNode suffixExpressionsTree(String[] seArray) {
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        for (String s : seArray) {
            switch (s) {
                case "+":
                case "-":
                case "*":
                case "/":
                    //如果遇到的是+,-,*,/运算符，那么就出栈两个元素，作为该运算符的左右子节点
                    TreeNode right = stack.pop();//先出栈的作为右子节点
                    TreeNode left = stack.pop();//后出栈的作为左子节点
                    TreeNode root = new TreeNode(s);//此运算符作为出栈两个元素的父节点
                    root.left = left;
                    root.right = right;
                    stack.push(root);//最后，也要将该运算符压栈
                    break;
                default:
                    //不是运算符，那么就是数字，如果遇到的是数字，那么就将其进行压栈
                    stack.push(new TreeNode(s));
            }
        }
        return stack.peek();//最后，栈空间只剩下一个元素，就是树的根节点
    }

    /*
     * 后序遍历二叉树
     * */
    public void TreeSort(TreeNode root) {
        TreeNode curr = root;
        LinkedList<TreeNode> stack = new LinkedList<>();//栈空间
        TreeNode pop = null;//前一个出栈的元素
        while (curr != null || !stack.isEmpty()) {

            if (curr != null) {
                stack.push(curr);//入栈
                curr = curr.left;//更新左子节点
            } else {//结点为null，说明左子树遍历完毕
                TreeNode peek = stack.peek();//栈顶元素
                if (peek.right == null || peek.right == pop) {
                    pop = stack.pop();//出栈
                    System.out.print(pop.val + " ");//后序打印
                } else {
                    curr = peek.right;//深入右子节点
                }
            }
        }
    }
}
