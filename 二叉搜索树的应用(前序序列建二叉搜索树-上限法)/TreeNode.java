
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    /*
     * 方法实现：
     * 依次处理prevorder中的每个值，返回创建好的结点或null
     * 1.如果超过上限，返回null，返回null作为孩子返回
     * 2.如果没超过上限，创建结点，并设置其左右孩子，左右孩子完整后返回
     * */
    public TreeNode bstFromPreorder(int[] preorder) {
        return insert(preorder, Integer.MAX_VALUE);
    }

    int i = 0;

    private TreeNode insert(int[] prerorder, int max) {
        if (i == prerorder.length) {
            return null;
        }
        int val = prerorder[i];
        if (val > max) {
            return null;
        }
        TreeNode node = new TreeNode(val);
        i++;
        node.left = insert(prerorder, val);
        node.right = insert(prerorder, max);
        return node;
    }
}
