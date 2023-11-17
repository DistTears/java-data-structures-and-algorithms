/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-17
 * Time: 23:05
 */
/*
 * ===================================================
 * 二叉搜索树不平衡的四种情况： - bf(平衡因子)
 * 1.LL
 * ---失衡节点的bf>1，即左边更高
 * ---失衡结点的左孩子的bf>=0，即左孩子这边也是左边更高或等高
 * -------------------------------------------------------------
 * 2.LR
 * ---失衡节点的bf>1，即左边更高
 * ---失衡结点的左孩子的bf<0，即左孩子这边是右边更高
 * ----------------------------------------------------------
 * 3.RL
 * ---失衡结点的bf<-1，即右边更高
 * ---失衡结点的右孩子的bf>0，即右孩子这边左边更高
 * --------------------------------------------------------------
 * 4.RR
 * ---失衡结点的bf<-1，即右边更高
 * ---失衡结点的右孩子的bf<=0，即右孩子这边右边更高或等高
 *
 * */
public class TreeNode {
    int key;//键
    int val;//值
    TreeNode left;//左子结点
    TreeNode right;//右子结点
    int height = 1;//高度，默认是1

    public TreeNode(int key, int val, TreeNode left, TreeNode right, int height) {
        this.key = key;
        this.val = val;
        this.left = left;
        this.right = right;
        this.height = height;
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int key, int val) {
        this.key = key;
        this.val = val;
    }

    /*
     * ===============================================================================
     * 方法作用：根据结点获取该结点处于位置的高度
     * 参数：要查询高度的结点
     * return：返回该给定结点的高度值
     * 方法实现：为什么结点的属性中已经具有了height高度，那么为什么还要写这个方法提取结点的高度呢？
     * ---因为，当结点为null的时候，这个结点是没有高度的，那么也就是0，但是当结点为null的时候无法使用.调用
     * ---属性，所以设置一个独特的方法
     * */
    private int getHight(TreeNode node) {
        return node == null ? 0 : node.height;
    }

    /*
     * ==========================================================================================
     * 方法作用：在插入，删除等操作后更新结点的高度
     * 参数：要被更新高度的结点
     * return：无
     * 方法实现：由图我们可以知道，每个结点的高度都和其左子树的高度和右子树的高度有关，
     * ---所以，我们要找到给定结点的左子树和右子树最大的那个高度，并让其+1就是该结点的高度
     * */
    private void updateHeight(TreeNode node) {
        node.height = Math.max(getHight(node.left), getHight(node.right));
    }

    /*
     * ============================================================================================
     * 方法作用：判断二叉搜索树是否平衡(求二叉搜索树的平衡因子)
     * 参数：树的根节点
     * return：int数值，如果0 1 -1那么说明平衡 如果<-1||>1那么不平衡
     * 方法实现：判断二叉搜索树是否平衡的条件就是从每个结点的左子树和右子树的最大高度差不超过1，
     * ---所以，我们只需要调用getHight()方法求得左子树和右子树的高度差即可
     * */
    private int bf(TreeNode node) {
        return getHight(node.left) - getHight(node.right);
    }

}
