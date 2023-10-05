import java.util.*;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-10-05
 * Time: 23:11
 */
/*
 * 这个类是基于队列从而实现的二叉树的层序排列
 * */
public class TreeNode implements Comparable<TreeNode> {
    /*
     * 类：这是一个二叉树的节点类
     * 类的属性：一个二叉树的节点应该具有三个节点1.节点的值 2.节点的左子节点 3.节点的右子节点
     * */
    int val;//树节点的值
    TreeNode left;//节点的左子节点
    TreeNode right;//节点的右子节点

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(TreeNode left, int val, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    public TreeNode() {
    }

    /*
     * 方法作用：按照层序的关系将二叉树进行排列
     * 参数：二叉树的根节点
     * return：返回一个List集合
     * 方法的实现：创建一个队列，初始的时候将将二叉树的根节点先放入队列中，然后循环使用poll方法,对队列中的头元素
     * ---进行保留，并删除，其次判断该几点是否存在左子节点和右子节点，存在就将其添加到队列的尾部，
     * ---所以，循环的终止条件就是，队列是否为空 -isEmpty()
     * */
    public static void levelOrder(TreeNode root) {
        //PriorityQueue是一个优先级队列，泛型是自定义类要实现比较器指定比较规则
        PriorityQueue<TreeNode> queue = new PriorityQueue<>();//创建队列
        ArrayList<Integer> list = new ArrayList<>();
        queue.offer(root);//将二叉树的根节点放入队列中
        while (!queue.isEmpty()) {//循环终止的条件是队列为空
            TreeNode node = queue.poll();//保留队列中的头元素并删除
            if (node.left != null) {
                queue.offer(node.left);//存在左子节点就保存
            }
            if (node.right != null) {
                queue.offer(node.right);//存在右子节点就保存
            }
            list.add(node.val);
            System.out.print(node.val + " ");
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(
                new TreeNode(
                        new TreeNode(4),
                        2,
                        new TreeNode(5)
                ),
                1,
                new TreeNode(
                        new TreeNode(6),
                        3,
                        new TreeNode(7)
                )
        );
        levelOrder(root);
    }

    @Override
    public int compareTo(TreeNode o) {
        return this.val - o.val;
    }
}
