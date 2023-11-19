import javax.print.DocFlavor;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-19
 * Time: 11:12
 */
/*
 * 红黑树 - 概念：
 * ======================================================================
 * 什么是红黑树？ - 红黑树也是一种自平衡的二叉搜索树，比较AVL树(平衡二叉搜索树，插入和删除旋转的次数更少)
 * ------------------------------------------------------------------------------------------
 * 红黑树的特性：
 * 1.所有的结点都只有两种颜色：红色和黑色
 * 2.所有的null结点都是黑色
 * 3.红色的结点不能够相邻
 * 4.根节点都是黑色
 * 5.从根到任意一个叶子节点，黑色的结点的个数是相同的(自平衡)
 * --------------------------------------------------------------------------------------
 * */
/*
 * ===========================================================================
 * 类的作用：红黑树结点的类
 * 其中的属性：
 * 1.除了结点通用的键key，值val，左子节点left和右子结点right外还应该有
 * 2.父亲结点：parent
 * 3.结点的颜色：color
 * */
enum Color {
    RED, BALACK
}

public class TreeNode {
    int key;//键
    int val;//值
    TreeNode left;//左子节点
    TreeNode right;//右子节点
    TreeNode parent;//父亲结点
    Color color = Color.RED;//结点的颜色，默认是红色

    public TreeNode(int key, int val) {
        this.key = key;
        this.val = val;
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int key, int val, TreeNode left, TreeNode right, TreeNode parent, Color color) {
        this.key = key;
        this.val = val;
        this.left = left;
        this.right = right;
        this.parent = parent;
        this.color = color;
    }

    /*
     * =======================================================================
     * 方法作用：判断当前调用该方法的结点是否是左子节点
     * 参数：无
     * return：是左子节点则return true，否则，return false
     * 方法作用：
     * ---首先查看该结点的父节点是否存在，如果不存在父节点，那么就说明该节点不是左子节点
     * ---如果该父节点存在，那么再使用该结点的父节点的左子节点判断与当前节点是否一致，
     * ---如果一致则说明当前节点是左子节点
     * */
    public boolean isLeftTreeNode() {
        return parent != null && parent.left == this;
    }

    /*
     * ========================================================================
     * 方法作用：查看当前节点的叔叔节点(也就是父节点的兄弟节点)
     * 参数：无
     * return：返回当前节点的叔叔节点
     * 方法作用：
     * ---首先，如果当前节点的父节点或者爷爷节点都是null的情况下，是没有叔叔节点的(也就是当前节点为根节点，或者父亲节点是根节点的情况)
     * ---直接返回null
     * ---然后，判断如果当前节点的父节点是左子节点，那么就parent.parent调用其爷爷节点并.right，这就是叔叔节点
     * ---否则，就是右子节点，那么就parent.parent调用其爷爷节点并.left，这就是叔叔节点
     * */
    public TreeNode uncle() {
        if (parent == null || parent.parent == null) {
            //如果当前节点的父节点或者爷爷节点都是null的情况下，是没有叔叔节点的(也就是当前节点为根节点，或者父亲节点是根节点的情况)
            return null;
        }
        if (parent.isLeftTreeNode()) {
            //判断如果当前节点的父节点是左子节点，那么就parent.parent调用其爷爷节点并.right，这就是叔叔节点
            return parent.parent.right;
        } else {
            //就是右子节点，那么就parent.parent调用其爷爷节点并.left，这就是叔叔节点
            return parent.parent.left;
        }
    }

    /*
     * ===============================================================================
     * 方法作用：查找当前节点的兄弟类
     * 参数：无
     * return：返回当前节点的兄弟类
     * 方法实现：
     * 1.首先，如果当前节点的父亲类为null，那么说明当前节点是根节点，没有其兄弟节点return null
     * 2.然后，开始判断，如果当前节点是左子节点，那么return 当前节点父节点的右子节点
     * 3.如果当前节点是右子节点，那么return 当前节点父节点的左子节点
     * */
    public TreeNode sibling() {
        if (parent == null) {
            //如果当前节点的父亲类为null，那么说明当前节点是根节点，没有其兄弟节点return null
            return null;
        }
        if (this.isLeftTreeNode()) {
            //开始判断，如果当前节点是左子节点，那么return 当前节点父节点的右子节点
            return parent.right;
        } else {
            //如果当前节点是右子节点，那么return 当前节点父节点的左子节点
            return parent.left;
        }
    }
}

//红黑树的类
class RedBalackTree {
    TreeNode root;//树的根节点

    /*
     * =====================================================================
     * 方法作用：判断当前节点是否是红色
     * 参数：要判断的节点
     * return：是红色return true，否则，return false
     * 方法实现：当前节点不是null，并且其color属性==RED那么就是红色
     * */
    public Boolean isRed(TreeNode node) {
        return node != null && node.color == Color.RED;
    }

    /*
     * =====================================================================
     * 方法作用：判断当前节点是否是黑色
     * 参数：要判断的节点
     * return：是红色return false，否则，return true
     * 方法实现：当前节点不是null，并且其color属性==BALACK那么就是黑色
     * */
    public Boolean isBalack(TreeNode node) {
        return !isRed(node);
    }

    /*
     * ===================================================================
     * 方法作用：右旋红黑树
     * 参数：要被右旋的红黑树的根节点
     * return：无
     * 方法实现：
     * */
    public void rightRotat(TreeNode pink) {
        TreeNode parent = pink.parent;
        TreeNode yellow = pink.left;
        TreeNode green = yellow.right;
        if (green != null) {
            green.parent = pink;
        }
        yellow.right = pink;
        yellow.parent = parent;
        pink.left = green;
        pink.parent = yellow;
        if (parent == null) {
            root = yellow;
        } else if (parent.left == pink) {
            parent.left = yellow;
        } else {
            parent.right = yellow;
        }
    }

    /*
     * ===================================================================
     * 方法作用：左旋红黑树
     * 参数：要被左旋的红黑树的根节点
     * return：无
     * 方法实现：
     * */
    public void leftRotat(TreeNode pink) {
        TreeNode parent = pink.parent;
        TreeNode yellow = pink.right;
        TreeNode green = yellow.left;
        if (green != null) {
            green.parent = pink;
        }
        yellow.left = pink;
        yellow.parent = parent;
        pink.right = green;
        pink.parent = yellow;
        if (parent == null) {
            root = yellow;
        } else if (parent.right == pink) {
            parent.right = yellow;
        } else {
            parent.left = yellow;
        }
    }
}
