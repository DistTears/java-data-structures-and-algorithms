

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
 * 2.最小值 - min()方法 - 在树中找到那个键最小的那个结点的值
 * 3.最大值 - max()方法 - 在树中找到那个键最大的那个结点的值
 * 4.插入 - put(int key,Object value) - 向树中插入一个节点(如果存在则更新，如果不存在则插入)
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
    ==========================================================================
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
        return doGet1(root, key);
    }

    /*
    ==========================================================================
    * 方法作用：根据键去查找值的递归算法
    * */
    private Object doGet1(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.key > key) {
            return doGet1(root.left, key);
        } else if (root.key < key) {
            return doGet1(root.right, key);
        } else {
            return root.value;
        }
    }

    /*
     * =========================================================================
     * 方法作用：根据键去查找值的非递归算法
     * 要注意的是：如果递归的返回条件就是深入递归的话，那么非递归的方法会比递归的方法更快
     * */
    private Object doGet2(int key) {
        TreeNode curr = root;//树的根节点
        while (curr != null) {
            if (key < curr.key) {
                curr = curr.left;
            } else if (key > curr.key) {
                curr = curr.right;
            } else {
                return curr.value;
            }
        }
        return null;//如果没有就是不存在该结点
    }

    /*
     * ============================================================================
     * 方法作用：在树中找到键最小的那个结点的值
     * 参数：无
     * return：键最小的那个结点的值
     * 方法实现：由于二叉搜索树的特性可知，如果想要找到树中键最大的那个结点的值，那么只需要找到树中最左边的那个结点的值
     * ---返回即可，因为，在二叉搜索树中，任意节点的左子树的键都比该节点小，右子树的键都比该节点大。
     * */
    public Object min() {
        return doMin1(root);
    }

    /*
     * ==============================================================================
     * 方法作用：递归实现，在树中找到键最小的那个节点的值
     * */
    private Object doMin1(TreeNode root) {
        if (root == null) {//如果根节点为null，那么说明没有子节点，那么更不能存在最小的那个值，返回null即可
            return null;
        }
        if (root.left == null) {//如果该节点不存在左子节点，那么该节点就是该树中最左边的那个节点
            return root.value;
        }
        return doMin1(root.left);//继续向左子节点递归
    }

    /*
     * ===================================================================================
     * 方法作用：非递归实现，在树中肇东键最小的那个节点的值
     * */
    private Object doMin2() {
        if (root == null) {
            return null;
        }
        TreeNode curr = root;//树的根节点
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.value;
    }

    /*
     * ============================================================================
     * 方法作用：在树中找到键最大的那个结点的值
     * 参数：无
     * return：键最小的那个结点的值
     * 方法实现：由于二叉搜索树的特性可知，如果想要找到树中键最大的那个结点的值，那么只需要找到树中最左边的那个结点的值
     * ---返回即可，因为，在二叉搜索树中，任意节点的左子树的键都比该节点小，右子树的键都比该节点大。
     * */
    public Object max() {
        return doMax1(root);
    }

    /*
     * ==============================================================================
     * 方法作用：递归实现，在树中找到键最小的那个节点的值
     * */
    private Object doMax1(TreeNode root) {
        if (root == null) {//如果根节点为null，那么说明没有子节点，那么更不能存在最大的那个值，返回null即可
            return null;
        }
        if (root.right == null) {//如果该节点不存在左子节点，那么该节点就是该树中最右边的那个节点
            return root.value;
        }
        return doMax1(root.right);//继续向右子节点递归
    }

    /*
     * ===================================================================================
     * 方法作用：非递归实现，在树中找到键最大的那个节点的值
     * */
    private Object doMax2() {
        if (root == null) {
            return null;
        }
        TreeNode curr = root;//树的根节点
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.value;
    }

    /*
     * =====================================================================================
     * 方法作用：向二叉树中插入新的节点(如果存在，那么将找到并更新，如果不存在，那么就插入)
     * 参数1：要插入节点的键
     * 参数2：要插入节点的值
     * return：void
     * 方法实现：由于该插入方法存在特殊要求(如果存在，那么将其找到并更新，如果不存在，那么就将其插入)，
     * ---所以，我们在实现之前：
     * 1.首先，我们需要在该二叉树中寻找该节点
     * 2.如果找到了该节点，那么就更新该节点的值即可
     * 3.如果没找到该节点，那么就将该节点插入应该插入的位置即可(先找到其父节点，在判断是左子节点还是右子节点)
     * 4.要注意的是：如果该树为空，将该新的节点作为树的根节点即可
     * */
    public void put(int key, Object value) {
        TreeNode curr = root;//树的根节点
        TreeNode parent = null;//树的根节点
        if (curr == null) {//如果树的根节点为空，那么将该新的节点作为树的根节点
            root = new TreeNode(key, value);
        }
        while (curr != null) {//循环去找到该树中是否存在该节点
            parent = curr;//记录上一次的节点
            if (key < curr.key) {
                curr = curr.left;
            } else if (key > curr.key) {
                curr = curr.right;
            } else {
                //如果存在该节点，就更新该节点的值
                curr.value = value;
                return;
            }
        }
        //如果不存在该节点，就创建该节点并将其插入到二叉搜索树中
        if (key < parent.key) {
            //该节点的键小于父节点的键，作为父节点的左子树
            parent.left = new TreeNode(key, value);
        } else {
            //该节点的键大于父节点的键，作为父节点的右子树
            parent.right = new TreeNode(key, value);
        }
    }

}
