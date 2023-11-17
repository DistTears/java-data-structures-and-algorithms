/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-17
 * Time: 13:28
 */
/*
====================================================================================
* 二叉树的应用：寻找最近的公共祖先 - 来自leetcode235
=====================================================================
解题思路： 寻找最近的公共祖先的两种思路：
1.当两个结点位于某个结点的两侧的时候，说明该节点就是两个结点的最近的公共祖先结点
2.如果两个结点位于某个结点的一侧的时候，那么两个结点的最近的公共祖先结点就是两个结点其中比较小的那个结点
* */
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}


class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (p.val < root.val && q.val < root.val || p.val > root.val && q.val > root.val) {
            //当两个结点位于某个结点的两侧的时候，说明该节点就是两个结点的最近的公共祖先结点
            //如果两个结点位于某个结点的一侧的时候，那么两个结点的最近的公共祖先结点就是两个结点其中比较小的那个结点
            if (p.val < root.val) {
                root = root.left;//如果都在左侧，那么就向左走去找
            } else {
                root = root.right;//如果都在右侧，那么就向右走去找
            }
        }
        return root;
    }
}
