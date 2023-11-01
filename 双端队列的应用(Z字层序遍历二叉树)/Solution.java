
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-01
 * Time: 23:41
 */
/*
 * 双端队列的应用(二叉树的Z字层序遍历) - leetcode103
 * ================================================================================
 * 就是：1
 *    2   3
 *  4  5 6  7
 * 8 9
 * ---------------------------------------------------------------------------------
 * 如上述图所示：该图是一个二叉树的模型，1为树的根节点，
 * ---那么如果按照以前的层序遍历，就是
 * 1
 * 2 3
 * 4 5 6 7
 * 8 9
 * ----------------------------------------------------------------------------------
 * 但是，这一题要求将该二叉树进行Z字遍历
 * 就是：
 * 1
 * 3 2
 * 4 5 6 7
 * 9 8
 * -----------------------------------------------------------------------------
 * 我们可以看出，奇数行是正常从左向右遍历的，但是偶数行，是从右向左遍历的，这就是突破口
 * ---根据我们刚学习的双端队列可是，当奇数的时候，使用offerLast方法将元素插入尾部即可
 * ---当是偶数行的时候，我们就得使用offerFirst方法将元素插入头部，就可以达到目的
 * */
@SuppressWarnings("all")
public class Solution {
    /*
     * 树的结点类
     * */
    static class TreeNode {
        int val;//结点的值
        TreeNode left;//左子节点
        TreeNode right;//右子节点

        public TreeNode(TreeNode left, int val, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> lists = new ArrayList<>();//二叉树各层都设置为一个集合，那么此集合就是代表一个二叉树
        if (root == null) {//如果根节点为null，那么直接返回一个空的二叉树集合
            return lists;
        }
        int c1 = 1;//每一层的节点数，第一层是1个结点
        LinkedList<TreeNode> queue = new LinkedList<>();//存放结点的队列
        queue.offer(root);
        boolean odd = true;//是奇数行，则为true
        while (!queue.isEmpty()) {//让队列为空的时候，循环终止
            LinkedList<Integer> deque = new LinkedList<>();//双端队列，用于存放各层的结点
            int c2 = 0;
            for (int i = 1; i <= c1; i++) {
                TreeNode n = queue.poll();//提取出队列中的结点
                if (odd) {//如果是奇数行
                    deque.offerLast(n.val);
                } else {//如果是偶数行
                    deque.offerFirst(n.val);
                }
                if (n.left != null) {//如果存在左子节点
                    queue.offer(n.left);
                    c2++;
                }
                if (n.right != null) {//如果存在右子节点
                    queue.offer(n.right);
                    c2++;
                }
            }
            odd = !odd;//更新奇偶行
            c1 = c2;//更新每层的节点数
            lists.add(deque);//存入该层的结点
        }
        return lists;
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
        List<List<Integer>> lists = zigzagLevelOrder(root);
        for (List<Integer> i : lists) {
            System.out.println(i);
        }

    }
}
