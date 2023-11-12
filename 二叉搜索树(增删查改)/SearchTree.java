

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-12
 * Time: 15:25
 */
/*
 * 二叉搜索树的增删查改
 * ==========================================================
 * 二叉搜索树的一些方法：
 * 1.查 - get(int key)方法 - 可以根据给定的键进行查值
 * ==========================================================
 * */
public class SearchTree {
    TreeNode root = null;//表示二叉搜索树的根节点

    public SearchTree(TreeNode root) {
        this.root = root;
    }

    /*
     * 类的作用：二叉搜索树的结点类
     * 类的属性：
     * 1.key - 代表每一个结点的键
     * 2.value - 代表每一个结点的值
     * 3.left - 代表结点的左子结点
     * 4.right - 代表结点的右子节点
     * */
    static class TreeNode {
        int key;//键
        Object value;//值
        TreeNode left;//结点的左子节点
        TreeNode right;//结点的右子节点

        public TreeNode(int key) {
            this.key = key;
        }

        public TreeNode(int key, Object value) {
            this.key = key;
            this.value = value;
        }

        public TreeNode(int key, Object value, TreeNode left, TreeNode right) {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    /*
     * 方法作用：从二叉搜索树中去查找给定键的值
     * 参数：键
     * return：返回查找到的结点的值
     * 方法实现：首先，由于二叉树的特性可知，任何一个结点的左子树的结点都比该结点小，右子树都比该结点的大
     * ---那么，我们就可以使用递归很容易的将其实现出来
     * ---1.如果给定的键是小于根结点的键的，那么就深入递归根节点的左子节点
     * ---2.如果给定的键是大于根结点的键的，那么就深入递归根结点的右子节点
     * ---3.否则，那么给定的键就是等于根节点的键，那么就返回该结点的值
     * ---最后，如果深入到的键为null，那么就说明没有结点了，递归终止
     * */
    public Object get(int key) {
        return fun(root, key);
    }

    private Object fun(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.key > key) {
            return fun(root.left, key);
        } else if (root.key < key) {
            return fun(root.right, key);
        } else {
            return root.value;
        }
    }

}
