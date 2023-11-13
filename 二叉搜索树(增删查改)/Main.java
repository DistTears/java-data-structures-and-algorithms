/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-12
 * Time: 15:37
 */
public class Main {
    public static void main(String[] args) {
        SearchTree.TreeNode r1 = new SearchTree.TreeNode(1, 1);
        SearchTree.TreeNode r3 = new SearchTree.TreeNode(3, 3);
        SearchTree.TreeNode r2 = new SearchTree.TreeNode(2, 2, r1, r3);
        SearchTree.TreeNode r5 = new SearchTree.TreeNode(5, 5);
        SearchTree.TreeNode r6 = new SearchTree.TreeNode(6, 6, r5, null);
        SearchTree.TreeNode r8 = new SearchTree.TreeNode(8, 8);
        SearchTree.TreeNode r7 = new SearchTree.TreeNode(7, 7, r6, r8);
        SearchTree.TreeNode r4 = new SearchTree.TreeNode(4, 4, r2, r7);
        SearchTree st = new SearchTree(r4);
        System.out.println("二叉树的搜索：");
        System.out.println(st.get(5));
        System.out.println("======================================");
        System.out.println("找到最小的那个键的值：");
        System.out.println(st.min());
        System.out.println("======================================");
        System.out.println("找到最大的那个键的值：");
        System.out.println(st.max());
        System.out.println("======================================");
        System.out.println("插入9这个节点");
        st.put(9, 9);
        System.out.println("二叉树的搜索：");
        System.out.println(st.get(9));
        System.out.println("======================================");
        System.out.println("找到9前任节点：");
        System.out.println(st.predecessor(9));
        System.out.println("======================================");
        System.out.println("找到1后任节点：");
        System.out.println(st.successor(1));
        System.out.println("======================================");

    }
}
